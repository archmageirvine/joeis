package irvine.oeis.a243;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A243771 Number of Dyck paths of semilength n having exactly two (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=U=(1,1) and 0=D=(1,-1).
 * @author Gregory Morse
 */
public class A243771 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A243771() {
    super(2, 2, true);
  }
}
