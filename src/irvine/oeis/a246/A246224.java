package irvine.oeis.a246;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A246224 Number of permutations of [n] with exactly four (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=up and 0=down.
 * @author Gregory Morse
 */
public class A246224 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A246224() {
    super(7, 4, false);
  }
}
