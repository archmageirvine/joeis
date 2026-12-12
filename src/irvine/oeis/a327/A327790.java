package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A327790 Decompose the multiplicative group of integers modulo n as a product of cyclic groups C_{k_1} X C_{k_2} X ... X C_{k_r}, where k_i &gt; 1, k_i divides k_j for i &lt; j; then a(n) = Product_{i=1..r} phi(k_i), phi = A000010.
 * @author Gregory Morse
 */
public class A327790 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A327790() {
    super(new A000027(), n -> {
      Z product = Z.ONE;
      for (final Z k : UnitGroup.invariantFactors(n)) {
        product = product.multiply(Functions.PHI.z(k));
      }
      return product;
    });
  }
}
