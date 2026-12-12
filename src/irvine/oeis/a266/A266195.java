package irvine.oeis.a266;

import java.util.BitSet;
import java.util.function.UnaryOperator;
import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.GreedyMultiplicationSequence;

/**
 * A266195
 * @author Gregory Morse
 */
public class A266195 extends GreedyMultiplicationSequence {

  private static UnaryOperator<Z> compatible(final Z factor) {
    final int[] positions = IntStream.range(0, factor.bitLength()).filter(factor::testBit).toArray();
    final BitSet distances = new BitSet();
    for (int j = 1; j < positions.length; ++j) {
      for (int i = 0; i < j; ++i) {
        distances.set(positions[j] - positions[i]);
      }
    }
    final int[] gaps = distances.stream().toArray();
    return n -> {
      // Product coefficients exceed one precisely when both factors
      // have two ones at the same distance. Mark the lower ends.
      Z blocked = Z.ZERO;
      for (final int gap : gaps) {
        blocked = blocked.or(n.shiftRight(gap));
      }
      final Z clashes = n.and(blocked);
      if (clashes.isZero()) {
        return n;
      }
      // Retain the longest possible prefix, set its next legal zero
      // above the first clash, and clear the whole remaining suffix.
      final Z low = Z.ONE.shiftLeft(clashes.bitLength()).subtract(1);
      final int k = n.or(blocked).or(low).add(1).getLowestSetBit();
      return n.shiftRight(k).add(1).shiftLeft(k);
    };
  }

  /** Construct the sequence. */
  public A266195() {
    super(A266195::compatible);
  }
}
