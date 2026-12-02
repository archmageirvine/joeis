package irvine.oeis.a246;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A246222 Number of permutations of [n] with exactly two (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=up and 0=down.
 * @author Gregory Morse
 */
public class A246222 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A246222() {
    super(7, 2, false);
  }
}
