package RACoinPackage;

import HelperClasses.MerkleTree;
import HelperClasses.CRF;

public class TransactionBlock {

  public Transaction[] trarray;
  public TransactionBlock previous;
  public MerkleTree Tree;
  public String trsummary;
  public String nonce;
  public String dgst;

  TransactionBlock(Transaction[] t) {
    trarray= new Transaction[t.length];
    for(int i=0;i<t.length;i++){
      trarray[i]=t[i];
    }
    previous=null;
   // Tree.Build(trarray);
    //trsummary=Tree.rootnode.val;
   MerkleTree tree1=new MerkleTree();
    trsummary=tree1.Build(trarray);
    Tree=tree1;
    dgst=null;
    nonce=null;
  }

  public boolean checkTransaction (Transaction t) {
    int f=0;
    for(int i=0;i<this.trarray.length;i++){
      if(trarray[i].coinID.equals(t.coinID)){
        f=f+1;
      }
      if(f==2){
        return false;
      }
    }
    TransactionBlock t1=this.previous;
    int check=0;
    while(t1!=t.coinsrc_block){
      for(int i=0;i<t1.trarray.length;i++){
        if(t1.trarray[i].coinID.equals(t.coinID)){
          check=1;
          break;
        }
      }
      if(check==1){
        break;
      }else{
        t1=t1.previous;
      }
    }
    if(check==1){
      return false;
    }else{
      if(t1!=null){
      for(int k=0;k<t1.trarray.length;k++){
        if(t1.trarray[k].coinID.equals(t.coinID)){
          if(t1.trarray[k].Destination==t.Source){
            return true;
          }else{
            return false;
          }
        }
      }
      return false;
    }else{
      return true;
    }
    }
  }
  public boolean checkTransaction1(Transaction t){
    TransactionBlock t1=this;
    int check=0;
    while(t1!=t.coinsrc_block){
      for(int i=0;i<t1.trarray.length;i++){
        if(t1.trarray[i].coinID.equals(t.coinID)){
          check=1;
          break;
        }
      }
      if(check==1){
        return false;
      }else{
        t1=t1.previous;
      }
    }
      if(t1!=null){
      for(int k=0;k<t1.trarray.length;k++){
        if(t1.trarray[k].coinID.equals(t.coinID) && t1.trarray[k].Destination==t.Source){
            return true;
          }
        }
        return false;
      }else{
      return true;
    }
    
  }
}
