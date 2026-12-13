package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A356603 Position in A356226 of first appearance of the n-th composition in standard order (row n of A066099).
 * @author Gregory Morse
 */
public class A356603 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A356603() {
    super(0, 0, A356603::least);
  }

  private static Z least(final int[] parts) {
    Z result = Z.ONE;
    // Each gapless group is least when all its prime indices coincide.
    // Successive groups must leave at least one unused prime index.
    for (int j = 0; j < parts.length; ++j) {
      result = result.multiply(Functions.PRIME.z(2L * j + 1).pow(parts[j]));
    }
    return result;
  }
}
