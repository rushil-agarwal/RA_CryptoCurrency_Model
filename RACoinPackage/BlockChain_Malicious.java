package RACoinPackage;

import HelperClasses.CRF;
import HelperClasses.*;

public class BlockChain_Malicious {

  public int tr_count;
  public static final String start_string = "RACoin";
  public TransactionBlock[] lastBlocksList;

  public static boolean checkTransactionBlock (TransactionBlock tB) {
    if(tB.dgst.substring(0,4).equals("0000")){
      CRF o1=new CRF(64);
      if(tB.previous==null){
        if(tB.dgst.equals(o1.Fn(start_string+"#"+tB.trsummary+"#"+tB.nonce))){
          MerkleTree m=new MerkleTree();
          m.Build(tB.trarray);
          if(tB.trsummary.equals(m.rootnode.val)){
            for(int i=0;i<tB.trarray.length;i++){
              if(tB.checkTransaction(tB.trarray[i])==false){
                return false;
              }
            }
            return true;

          }else{
            return false;
          }
        }else{
          return false;
        }
      }else{
        if(tB.dgst.equals(o1.Fn(tB.previous.dgst+"#"+tB.trsummary+"#"+tB.nonce))){
          MerkleTree m=new MerkleTree();
          m.Build(tB.trarray);
          if(tB.trsummary.equals(m.rootnode.val)){
            for(int i=0;i<tB.previous.trarray.length;i++){
              if(tB.checkTransaction(tB.trarray[i])==false){
                return false;
              }
            }
            return true;
          }else{
            return false;
          }
        }else{
          return false;
        }

      }
    }else{
      return false;
    }
  }

  public TransactionBlock FindLongestValidChain () {
    int maxnum=0;
    TransactionBlock b=this.lastBlocksList[0];
    for(int i=0;i<this.lastBlocksList.length;i++){
      TransactionBlock g=this.lastBlocksList[i];
      TransactionBlock g1=this.lastBlocksList[i];
      int count=0;
      int f=0;
      while(g!=null){
        if(checkTransactionBlock(g)==false){
          count=0;
          g=g.previous;
          f=1;
        }else{
          count=count+1;
          if(f==1){
            f=0;
            g1=g;
          }
          g=g.previous;
        }
      }
      if(count>maxnum){
        maxnum=count;
        b=g1;
      }
    }
    return b;
  }
  public Pair<TransactionBlock,Integer> FindLongestValidChain2 () {
    int maxnum=0;
    TransactionBlock b=this.lastBlocksList[0];
    int j=0;
    for(int i=0;i<this.lastBlocksList.length;i++){
      TransactionBlock g=this.lastBlocksList[i];
      TransactionBlock g1=this.lastBlocksList[i];
      int count=0;
      int f=0;
      while(g!=null){
        if(checkTransactionBlock(g)==false){
          count=0;
          g=g.previous;
          f=1;
        }else{
          count=count+1;
          if(f==1){
            f=0;
            g1=g;
          }
          g=g.previous;
        }
      }
      if(count>maxnum){
        maxnum=count;
        b=this.lastBlocksList[i];
        j=i;
      }
    }
    Pair<TransactionBlock,Integer> p1=new Pair<TransactionBlock,Integer>(b,j);
    p1.first=b;
    p1.second=j;
    return p1;
  }

  public void InsertBlock_Malicious (TransactionBlock newBlock) {
    
    if(FindLongestValidChain()!=FindLongestValidChain2().first){
      newBlock.previous=FindLongestValidChain();
      int i=0;
      while(lastBlocksList[i]!=null){
        i=i+1;
      }
      lastBlocksList[i]=newBlock;
    }else{
      newBlock.previous=FindLongestValidChain();
      lastBlocksList[FindLongestValidChain2().second]=newBlock;
    }
    int snum=1000000001;
    CRF o1=new CRF(64);
    if(newBlock.previous!=null){
    while(!o1.Fn(newBlock.previous.dgst+"#"+newBlock.trsummary+"#"+Integer.toString(snum)).substring(0, 4).equals("0000")){
      snum=snum+1;
    }
    newBlock.nonce=Integer.toString(snum);
    newBlock.dgst=o1.Fn(newBlock.previous.dgst+"#"+newBlock.trsummary+"#"+newBlock.nonce);
  }else{
    while(!o1.Fn(start_string+"#"+newBlock.trsummary+"#"+Integer.toString(snum)).substring(0, 4).equals("0000")){
      snum=snum+1;
    }
    newBlock.nonce=Integer.toString(snum);
    newBlock.dgst=o1.Fn(start_string+"#"+newBlock.trsummary+"#"+newBlock.nonce);
  }
  }
}
