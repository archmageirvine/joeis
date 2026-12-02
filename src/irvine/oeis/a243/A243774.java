package irvine.oeis.a243;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A243774 Number of Dyck paths of semilength n having exactly five (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=U=(1,1) and 0=D=(1,-1).
 * @author Gregory Morse
 */
public class A243774 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A243774() {
    super(7, 5, true);
  }
}
