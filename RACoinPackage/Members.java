package RACoinPackage;

import java.util.*;
import HelperClasses.*;

public class Members
 {

  public String UID;
  public List<Pair<String, TransactionBlock>> mycoins;
  public Transaction[] in_process_trans;

  public void initiateCoinsend(String destUID, RACoin_Honest RAobj) {
    Pair<String, TransactionBlock> p=mycoins.remove(0);
    String cd1=p.first;
    TransactionBlock b1=p.second;
    Transaction tobj=new Transaction();
    tobj.coinID=cd1;
    tobj.coinsrc_block=b1;
    for(int i=0;i<RAobj.memberlist.length;i++){
      if(RAobj.memberlist[i].UID.equals(destUID)){
        tobj.Destination=RAobj.memberlist[i];
        break;
      }
    }
   // tobj.Destination.UID=destUID;
    tobj.Source=this;
    tobj.next=null;
    tobj.previous=null;
    Transaction n[];
    if(in_process_trans==null){
    n=new Transaction[1];
    n[0]=tobj;
    in_process_trans=n;
    RAobj.pendingTransactions.AddTransactions(tobj);
    }else{
    n=new Transaction[in_process_trans.length+1];
    
    for(int i=0;i<in_process_trans.length;i++){
      n[i]=in_process_trans[i];
    }
    n[in_process_trans.length]=tobj;
    in_process_trans=n;
    RAobj.pendingTransactions.AddTransactions(tobj);
  }
  }
  public void initiateCoinsend(String destUID, RACoin_Malicious RAobj) {
    Pair<String, TransactionBlock> p=mycoins.remove(0);
    String cd1=p.first;
    TransactionBlock b1=p.second;
    Transaction tobj=new Transaction();
    tobj.coinID=cd1;
    tobj.coinsrc_block=b1;
    for(int i=0;i<RAobj.memberlist.length;i++){
      if(RAobj.memberlist[i].UID.equals(destUID)){
        tobj.Destination=RAobj.memberlist[i];
        break;
      }
    }
   // tobj.Destination.UID=destUID;
    tobj.Source=this;
    tobj.next=null;
    tobj.previous=null;
    Transaction n[];
    if(in_process_trans==null){
    n=new Transaction[1];
    n[0]=tobj;
    in_process_trans=n;
    RAobj.pendingTransactions.AddTransactions(tobj);
    }else{
    n=new Transaction[in_process_trans.length+1];
    
    for(int i=0;i<in_process_trans.length;i++){
      n[i]=in_process_trans[i];
    }
    n[in_process_trans.length]=tobj;
    in_process_trans=n;
    RAobj.pendingTransactions.AddTransactions(tobj);
  }
  }
  public List<Pair<String,String>> QueryDocument(MerkleTree m,int doc_idx,int numdocs){
		// Implement Code here
		int count=0;
		int num=numdocs;
		while(num!=1){
		num=num/2;
		count=count+1;
		}
		List<Pair<String,String>> path1=new ArrayList<Pair<String,String>>(count+1);
		Pair<String,String> p1=new Pair<String,String>(UID, UID);
		int num1=numdocs;
		int num2=doc_idx;
    
		TreeNode t=new TreeNode();
		t=m.rootnode;
    
		p1.first=t.val;
		p1.second=null;
		path1.add(0,p1);
		for(int i=0;i<count;i++){
			Pair<String,String> p2=new Pair<String,String>(UID,UID);
			if(num2<=(num1/2)){
				num1=num1/2;
				p2.first=t.left.val;
				p2.second=t.right.val;
				t=t.left;
				path1.add(0,p2);
			}else{
				num1=num1/2;
				num2=num2-num1;
				p2.first=t.left.val;
				p2.second=t.right.val;
				t=t.right;
				path1.add(0,p2);
			}
		}
		return path1;
	}
  public void addcoin(String coinid,TransactionBlock tb1){
    int l=0;
    int r=this.mycoins.size()-1;
    Pair<String,TransactionBlock> p=new Pair<String,TransactionBlock>(coinid,tb1);
    if(this.mycoins.size()==0){
      
      this.mycoins.add(0,p);
    }else{
      while(r>l){
        int x=l+(r-l)/2;
        if(Integer.parseInt(this.mycoins.get(x).first)<Integer.parseInt(coinid)){
          l=x+1;
        }else{
          r=x-1;
        }
      }
      if(r>=0){
      if(Integer.parseInt(this.mycoins.get(r).first)<Integer.parseInt(coinid)){
        this.mycoins.add(r+1, p);
      }else{
        this.mycoins.add(r,p);
    }
  }else{
    if(Integer.parseInt(this.mycoins.get(l).first)<Integer.parseInt(coinid)){
      this.mycoins.add(l+1, p);
    }else{
      this.mycoins.add(l,p);
  }
  }
  }
}
  public List<Pair<String,String>> revlist(List<Pair<String,String>> l){

      for(int i=0;i<l.size()/2;i++){
        String a;
        String b;
        a=l.get(i).first;
        b=l.get(i).second;
        l.get(i).first=l.get(l.size()-1-i).first;
        l.get(i).second=l.get(l.size()-1-i).second;
        l.get(l.size()-1-i).first=a;
        l.get(l.size()-1-i).second=b;
      }
      return l;
   
    

  }
  public Pair<List<Pair<String, String>>, List<Pair<String, String>>> finalizeCoinsend (Transaction tobj, RACoin_Honest RAObj) throws MissingTransactionException {
    TransactionBlock tB=RAObj.bChain.lastBlock;
    int p=0;
    int w=0;
    List<Pair<String, String>> l2=new ArrayList<Pair<String,String>>(0);
    
    while(tB!=null){
      for(int i=0;i<tB.trarray.length;i++){
        if(tB.trarray[i]==tobj){
          p=1;
          w=i;
          break;
        }
      }
      if(p==0){
        Pair<String,String> n1=new Pair<String,String>(tB.dgst,tB.previous.dgst+"#"+tB.trsummary+"#"+tB.nonce);
        n1.first=tB.dgst;
       // System.out.println(n1.first);
        n1.second=tB.previous.dgst+"#"+tB.trsummary+"#"+tB.nonce;
        l2.add(0,n1);
        tB=tB.previous;
      }else{
        Pair<String,String> n12=new Pair<String,String>(tB.dgst,tB.previous.dgst+"#"+tB.trsummary+"#"+tB.nonce);
        n12.first=tB.dgst;
        n12.second=tB.previous.dgst+"#"+tB.trsummary+"#"+tB.nonce;
        l2.add(0,n12);
        Pair<String,String> n123=new Pair<String,String>(tB.previous.dgst,null);
          n123.first=tB.previous.dgst;
          n123.second=null;    
        l2.add(0,n123);
        break;
      }
    }
    if(tB==null){
      throw new MissingTransactionException();
    }else{

      tobj.Destination.addcoin(tobj.coinID, tB);
      
      List<Pair<String, String>> l1=QueryDocument(tB.Tree, w,tB.trarray.length);

      int alpha=0;
      while(in_process_trans[alpha]!=tobj){
        alpha=alpha+1;
      }
      Transaction d1[];
      d1=new Transaction[in_process_trans.length-1];
      for(int i=0;i<alpha;i++){
        d1[i]=in_process_trans[i];
      }
      for(int j=alpha+1;j<in_process_trans.length;j++){
        d1[j-1]=in_process_trans[j];
      }
      in_process_trans=d1;
      Pair<List<Pair<String, String>>, List<Pair<String, String>>> o=new Pair<List<Pair<String, String>>, List<Pair<String, String>>>(l1,l2);
      o.first=l1;
      o.second=l2;
      return o;
    }
  }

  public void MineCoin(RACoin_Honest RAObj) {
    
    Transaction c[];
    c=new Transaction[RAObj.bChain.tr_count];
    int count=0;
    while(count!=RAObj.bChain.tr_count-1){
      try{
       Transaction a=RAObj.pendingTransactions.RemoveTransaction();
       int check=0;
       for(int i=0;i<count;i++){
        if(c[i].coinID.equals(a.coinID) || !RAObj.bChain.lastBlock.checkTransaction1(a)){
          check=1;
         }
       }
       if(check==0){
         c[count]=a;
         count=count+1;
       }
      }catch(EmptyQueueException e){}
    }
    
    RAObj.latestCoinID=Integer.toString(1+Integer.parseInt(RAObj.latestCoinID));
    Transaction miner=new Transaction();
    miner.coinID=RAObj.latestCoinID;
    miner.Source=null;
    miner.coinsrc_block=null;
    for(int i=0;i<RAObj.memberlist.length;i++){
      if(RAObj.memberlist[i].UID.equals(UID)){
        miner.Destination=RAObj.memberlist[i];
        break;
      }
    }

  //  miner.Destination.UID=this.UID;
    c[c.length-1]=miner;
    TransactionBlock b1=new TransactionBlock(c);
    RAObj.bChain.InsertBlock_Honest(b1);

    this.addcoin(RAObj.latestCoinID, b1);
    
  }  

  public void MineCoin(RACoin_Malicious RAObj) {
    Transaction c[];
    c=new Transaction[RAObj.bChain.tr_count];
    int count=0;
    while(count!=RAObj.bChain.tr_count-1){
      try{
       Transaction a=RAObj.pendingTransactions.RemoveTransaction();
      
       int check=0;
       for(int i=0;i<count;i++){
         if(c[i]==a){
          check=1;
         }
       }
       if(check==0){
         c[count]=a;
         count=count+1;

       }
      }catch(EmptyQueueException e){}
    }
    RAObj.latestCoinID=Integer.toString(1+Integer.parseInt(RAObj.latestCoinID));
    Transaction miner=new Transaction();
    miner.coinID=RAObj.latestCoinID;
    miner.Source=null;
    miner.coinsrc_block=null;
    for(int i=0;i<RAObj.memberlist.length;i++){
      if(RAObj.memberlist[i].UID.equals(UID)){
        miner.Destination=RAObj.memberlist[i];
        break;
      }
    }
    c[c.length-1]=miner;
    TransactionBlock b1=new TransactionBlock(c);
    RAObj.bChain.InsertBlock_Malicious(b1);
    this.addcoin(RAObj.latestCoinID, b1);
  }  
}
