package irvine.oeis.a298;

import irvine.oeis.GreedyWeightMatch;

/**
 * A298847 Lexicographically earliest sequence of distinct positive terms such that, for any n &gt; 0, the number of ones in the binary expansion of n equals one plus the number of zeros in the binary expansion of a(n).
 * @author Gregory Morse
 */
public class A298847 extends GreedyWeightMatch {

  /** Construct the sequence. */
  public A298847() {
    super(1, n -> Long.bitCount(n) - 1, n -> Long.SIZE - Long.numberOfLeadingZeros(n) - Long.bitCount(n));
  }
}
