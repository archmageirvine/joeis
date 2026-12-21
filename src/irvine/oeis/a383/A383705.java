package irvine.oeis.a383;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A383705 Numerator of Dirichlet g.f.: Sum_{n&gt;=1} a(n)/n^s = zeta(s)^(2/3).
 * @author Gregory Morse
 */
public class A383705 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A383705() {
    super(2, 3, 0, false);
  }
}
