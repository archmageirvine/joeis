package irvine.oeis.a219;

import irvine.oeis.a216.A216839;

/**
 * A219118 E.g.f.: Sum_{n&gt;=0} log(1 + x*exp(2*n*x))^n / n!.
 * @author Gregory Morse
 */
public class A219118 extends A216839 {

  @Override
  protected long factor(final long j, final long k, final int r) {
    return 2 * j * k;
  }
}
