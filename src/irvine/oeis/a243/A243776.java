package irvine.oeis.a243;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A243776 Number of Dyck paths of semilength n having exactly seven (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=U=(1,1) and 0=D=(1,-1).
 * @author Gregory Morse
 */
public class A243776 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A243776() {
    super(10, 7, true);
  }
}
