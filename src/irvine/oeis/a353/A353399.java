package irvine.oeis.a353;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A353399 Numbers whose product of prime exponents equals the product of prime shadows of its prime indices.
 * @author Gregory Morse
 */
public class A353399 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A353399() {
    super(1, 1, new A353394(), (n, v) -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z prod = Z.ONE;
      for (final Z q : fs.toZArray()) {
        prod = prod.multiply(fs.getExponent(q));
      }
      return prod.equals(v);
    });
  }
}
