package irvine.oeis.a219;

import irvine.oeis.a216.A216839;

/**
 * A219119 Expansion of e.g.f.: Sum_{n&gt;=0} log(1 + x/(1-x)^n)^n / n!.
 * @author Gregory Morse
 */
public class A219119 extends A216839 {

  @Override
  protected long factor(final long j, final long k, final int r) {
    return j * k + r;
  }
}
