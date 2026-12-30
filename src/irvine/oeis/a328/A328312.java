package irvine.oeis.a328;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a048.A048103;

/**
 * A328312 a(n) is the product of (1+A328311(x)) applied over all values x obtained when arithmetic derivative (A003415) is iterated starting from x=n, until 1 is encountered, or 0 if no 1 is ever encountered (in which case such product would be infinite).
 * @author Gregory Morse
 */
public class A328312 extends LambdaSequence {

  private static final A048103 FREE = new A048103();

  /** Construct the sequence. */
  public A328312() {
    super(1, n -> {
      Z x = Z.valueOf(n);
      Z product = Z.ONE;
      int degree = Jaguar.factor(x).maxExponent();
      while (!x.isOne()) {
        // A divisor p^p persists under differentiation.
        if (!FREE.is(x)) {
          return Z.ZERO;
        }
        x = Functions.ARD.z(x);
        final int next = Jaguar.factor(x).maxExponent();
        product = product.multiply(2 + next - degree);
        degree = next;
      }
      return product;
    });
  }
}
