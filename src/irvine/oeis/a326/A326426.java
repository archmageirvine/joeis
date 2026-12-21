package irvine.oeis.a326;

/**
 * A326426 E.g.f.: 2*cosh(1) - Sum_{n&gt;=0} (1 + x^n)^n * exp(-x^n) / n!.
 * @author Gregory Morse
 */
public class A326426 extends A326425 {

  @Override
  protected int sign(final int u, final int v) {
    return (v & 1) == 0 ? -1 : 1;
  }
}
