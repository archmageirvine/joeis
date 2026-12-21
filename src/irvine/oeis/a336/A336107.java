package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A336107 Number of permutations of the prime indices of n with at least one non-singleton run, or non-separations.
 * @author Gregory Morse
 */
public class A336107 extends HeinzWords {

  /**
   * Count words containing an adjacent repeated letter.
   * @param counts letter multiplicities
   * @return number of such words
   */
  public static Z nonseparated(final int[] counts) {
    return words(counts).subtract(separated(counts));
  }

  /** Construct the sequence. */
  public A336107() {
    super(p -> nonseparated(CompositionParts.runLengths(p)));
  }
}
