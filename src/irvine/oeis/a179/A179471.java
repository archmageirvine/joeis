package irvine.oeis.a179;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A179471 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} A(2^n*x^n)*x^n/n ).
 * @author Gregory Morse
 */
public class A179471 extends Sequence0 {

  private final LogDerivativeTransform mA = new LogDerivativeTransform(new LambdaSequence(1, this::derivative));

  private Z derivative(final long n) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final long k = d.longValueExact();
      sum = sum.add(mA.a(n / k - 1).multiply(n / k).shiftLeft(n - k));
    }
    return sum;
  }

  @Override
  public Z next() {
    return mA.next();
  }
}
