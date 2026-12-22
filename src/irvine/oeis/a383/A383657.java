package irvine.oeis.a383;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A383657 Numerator of Dirichlet g.f.: Sum_{n&gt;=1} a(n)/n^s = zeta(s)^(3/2).
 * @author Gregory Morse
 */
public class A383657 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A383657() {
    super(3, 2, 0, false);
  }
}
