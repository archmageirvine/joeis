package irvine.oeis.a243;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A243772 Number of Dyck paths of semilength n having exactly three (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=U=(1,1) and 0=D=(1,-1).
 * @author Gregory Morse
 */
public class A243772 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A243772() {
    super(5, 3, true);
  }
}
