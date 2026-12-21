package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A335450 Number of (2,1,2)-avoiding permutations of the prime indices of n.
 * @author Gregory Morse
 */
public class A335450 extends HeinzWords {

  // Insert all copies of the next letter in one gap of the previous word.
  private static Z avoid(final int[] counts) {
    Z result = Z.ONE;
    int size = 0;
    for (final int count : counts) {
      result = result.multiply(size + 1);
      size += count;
    }
    return result;
  }

  /** Construct the sequence. */
  public A335450() {
    super(p -> avoid(CompositionParts.runLengths(CompositionParts.reverse(p))));
  }
}
