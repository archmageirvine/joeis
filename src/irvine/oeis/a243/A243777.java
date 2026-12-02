package irvine.oeis.a243;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A243777 Number of Dyck paths of semilength n having exactly eight (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=U=(1,1) and 0=D=(1,-1).
 * @author Gregory Morse
 */
public class A243777 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A243777() {
    super(10, 8, true);
  }
}
