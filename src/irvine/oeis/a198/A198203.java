package irvine.oeis.a198;

import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a027.A027907;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A198203 G.f.: exp( Sum_{n&gt;=0} [ Sum_{k=0..2*n} A027907(n,k)^n * x^k ]* x^n/n ), where A027907 is the triangle of trinomial coefficients.
 * of trinomial coefficients.
 * @author Gregory Morse
 */
public class A198203 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A198203() {
    this(new A027907());
  }

  private A198203(final A027907 model) {
    super(new LambdaSequence(1, n -> Integers.SINGLETON.sum((n + 2) / 3, n, j ->
      model.a(j, Math.min(n - j, 3 * j - n)).pow(j).multiply(n).divide(j))));
  }
}
