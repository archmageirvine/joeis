package irvine.oeis.a305;

import java.util.Map;
import java.util.function.Function;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.BinaryPolynomialTransforms;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A305421 GF(2)[X] factorization prime shift towards larger terms.
 * @author Gregory Morse
 */
public class A305421 extends SimpleTransformSequence {

  static Z shift(final Z n, final Function<Z, Z> step) {
    Z product = Z.ONE;
    for (final Map.Entry<Z, Integer> e : BinaryPolynomial.factor(n).entrySet()) {
      final Z p = step.apply(e.getKey());
      for (int k = 0; k < e.getValue(); ++k) {
        product = BinaryPolynomial.multiply(product, p);
      }
    }
    return product;
  }

  static Z up(final Z n) {
    return shift(n, p -> BinaryPolynomialTransforms.nextIrreducible(p.add(1)));
  }

  /** Construct the sequence. */
  public A305421() {
    super(1, new A000027(), A305421::up);
  }
}
