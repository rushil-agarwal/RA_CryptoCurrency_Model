package RACoinPackage;
import HelperClasses.Pair;
public class Moderator
 {

  public void initializeRACoin(RACoin_Honest RAObj, int coinCount) {
    int coinid=100000;
    Transaction[] t1;
    t1=new Transaction[coinCount];
    int m=0;
    Members m2=new Members();
    m2.UID="Moderator";
    for(int i=0;i<coinCount;i++){
      Transaction t=new Transaction();
      t.coinID=Integer.toString(coinid);
      t.Source=m2;
      if(m==RAObj.memberlist.length){
        m=0;
      }
      t.Destination=RAObj.memberlist[m];
      t.coinsrc_block=null;
      t.next=null;
      t.previous=null;
      t1[i]=t;
      RAObj.latestCoinID=Integer.toString(coinid);
      coinid=coinid+1;
      m=m+1;
    }
    int m1=0;
    for(int j=0;j<coinCount/RAObj.bChain.tr_count;j++){
    Transaction[] t2;
    t2=new Transaction[RAObj.bChain.tr_count];
    for(int k=0;k<RAObj.bChain.tr_count;k++){
      t2[k]=t1[(RAObj.bChain.tr_count*j)+k];
    }
      TransactionBlock tb1=new TransactionBlock(t2);
      for(int k=0;k<RAObj.bChain.tr_count;k++){
        Pair<String, TransactionBlock> p1=new Pair<String, TransactionBlock>(t1[(RAObj.bChain.tr_count*j)+k].coinID,tb1);
        RAObj.memberlist[m1].mycoins.add(p1);
        m1=m1+1;
        if(m1==RAObj.memberlist.length){
          m1=0;
        }
      }
      RAObj.bChain.InsertBlock_Honest(tb1);
    }
  }
    
  public void initializeRACoin(RACoin_Malicious RAObj, int coinCount) {
    int coinid=100000;
    Transaction[] t1;
    t1=new Transaction[coinCount];
    int m=0;
    Members m2=new Members();
    m2.UID="Moderator";
    for(int i=0;i<coinCount;i++){
      Transaction t=new Transaction();
      t.coinID=Integer.toString(coinid);
      t.Source=m2;
      if(m==RAObj.memberlist.length){
        m=0;
      }
      t.Destination=RAObj.memberlist[m];
      t.coinsrc_block=null;
      t.next=null;
      t.previous=null;
      t1[i]=t;
      RAObj.latestCoinID=Integer.toString(coinid);
      coinid=coinid+1;
      m=m+1;
    }
    int m1=0;
    for(int j=0;j<coinCount/RAObj.bChain.tr_count;j++){
    Transaction[] t2;
    t2=new Transaction[RAObj.bChain.tr_count];
    for(int k=0;k<RAObj.bChain.tr_count;k++){
      t2[k]=t1[(RAObj.bChain.tr_count*j)+k];
    }
      TransactionBlock tb1=new TransactionBlock(t2);
      for(int k=0;k<RAObj.bChain.tr_count;k++){
        Pair<String, TransactionBlock> p1=new Pair<String, TransactionBlock>(t1[(RAObj.bChain.tr_count*j)+k].coinID,tb1);
        RAObj.memberlist[m1].mycoins.add(p1);
        m1=m1+1;
        if(m1==RAObj.memberlist.length){
          m1=0;
        }
      }
      RAObj.bChain.InsertBlock_Malicious(tb1);
    }
  }
}
