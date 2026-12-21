package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A383014 Numbers whose prime indices can be partitioned into constant blocks with a common sum.
 * @author Gregory Morse
 */
public class A383014 extends HeinzPartitionSequence {

  private static boolean constantBlocks(final int[] parts) {
    // A common block sum divides every run sum and is a multiple of each part.
    int g = 0;
    for (final int s : CompositionParts.runSums(parts)) {
      g = Functions.GCD.i(g, s);
    }
    for (final int part : parts) {
      if (g % part != 0) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A383014() {
    super(true, A383014::constantBlocks);
  }
}
