package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A335449 Number of (1,2,1)-avoiding permutations of the prime indices of n.
 * @author Gregory Morse
 */
public class A335449 extends HeinzWords {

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
  public A335449() {
    super(p -> avoid(CompositionParts.runLengths(p)));
  }
}
