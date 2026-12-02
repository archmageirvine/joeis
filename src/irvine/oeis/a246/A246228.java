package irvine.oeis.a246;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A246228 Number of permutations of [n] with exactly eight (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=up and 0=down.
 * @author Gregory Morse
 */
public class A246228 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A246228() {
    super(15, 8, false);
  }
}
