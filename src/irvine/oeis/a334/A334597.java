package irvine.oeis.a334;

import irvine.math.z.Binomial;
import irvine.oeis.FiniteSequence;

/**
 * A334597 Dimensions of the finite-dimensional Lie algebras of type E_n (n=3,...,8).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A334597 extends FiniteSequence {

  /** Construct the sequence. */
  public A334597() {
    super(3, FINITE, new int[0]);
    for (int n = 3; n <= 8; ++n) {
      // The roots in the del Pezzo model are differences of exceptional classes
      // and the signed classes of lines, conics and cubics with a double point.
      add(Binomial.binomial(n, 3).add(Binomial.binomial(n, 6)).multiply2()
        .add(Binomial.binomial(n, 8).multiply(16)).add(n * n));
    }
  }
}
