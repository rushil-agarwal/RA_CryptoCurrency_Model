package RACoinPackage;

import HelperClasses.CRF;

public class BlockChain_Honest {

  public int tr_count;
  public static final String start_string = "RACoin";
  public TransactionBlock lastBlock;

  public void InsertBlock_Honest (TransactionBlock newBlock) {
    newBlock.previous=lastBlock;
    lastBlock=newBlock;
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
