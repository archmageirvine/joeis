package irvine.oeis.a243;

import irvine.oeis.base.DyckPathPatternArray;

/**
 * A243833 Number A(n,k) of Dyck paths of semilength n having exactly seven (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of k, where 1=U=(1,1) and 0=D=(1,-1); square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A243833 extends DyckPathPatternArray {

  /** Construct the sequence. */
  public A243833() {
    super(7);
  }
}
