package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternArray;

/**
 * A243827 Number A(n,k) of Dyck paths of semilength n having exactly one occurrence of the consecutive step pattern given by the binary expansion of k, where 1=U=(1,1) and 0=D=(1,-1); square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A243827 extends DyckPathPatternArray {

  /** Construct the sequence. */
  public A243827() {
    super(1);
  }
}
