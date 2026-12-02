package irvine.oeis.a243;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A243779 Number of Dyck paths of semilength n having exactly ten (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=U=(1,1) and 0=D=(1,-1).
 * @author Gregory Morse
 */
public class A243779 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A243779() {
    super(15, 10, true);
  }
}
