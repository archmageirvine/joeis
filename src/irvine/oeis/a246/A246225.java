package irvine.oeis.a246;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A246225 Number of permutations of [n] with exactly five (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=up and 0=down.
 * @author Gregory Morse
 */
public class A246225 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A246225() {
    super(15, 5, false);
  }
}
