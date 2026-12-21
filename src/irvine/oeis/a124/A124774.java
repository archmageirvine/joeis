package irvine.oeis.a124;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A124774 Multinomial coefficients for compositions in standard order.
 * @author Gregory Morse
 */
public class A124774 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124774() {
    super(0, 0, p -> {
      Z prod = Z.ONE;
      int total = 0;
      for (int k = p.length - 1; k >= 0; --k) {
        total += p[k];
        prod = prod.multiply(Binomial.binomial(total, p[k]));
      }
      return prod;
    });
  }
}
