package irvine.oeis.a246;

import irvine.oeis.BinaryStepPatternOccurrences;

/**
 * A246226 Number of permutations of [n] with exactly six (possibly overlapping) occurrences of the consecutive step pattern given by the binary expansion of n, where 1=up and 0=down.
 * @author Gregory Morse
 */
public class A246226 extends BinaryStepPatternOccurrences {

  /** Construct the sequence. */
  public A246226() {
    super(15, 6, false);
  }
}
