package irvine.oeis.a226;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A226908 L.g.f. L(x) = Sum_{n&gt;=1} a(n)*x^n/n  satisfies:  exp(L(x)) = 1 + x*exp( Sum_{n&gt;=1} a(n)*exp(L(x^n))*x^n/n ).
 * a(n)*exp(L(x^n))*x^n/n ).
 * @author Gregory Morse
 */
public class A226908 extends Sequence1 {

  /** Construct the sequence. */
  public A226908() {
    mA.next();
  }

  private final A226907 mA = new A226907();

  @Override
  public Z next() {
    mA.next();
    return mA.logarithmicDerivative();
  }
}
