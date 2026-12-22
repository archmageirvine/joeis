package irvine.oeis.a256;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A256693 From fifth root of Riemann zeta function: form Dirichlet series Sum b(n)/n^x whose fifth power is zeta function; sequence gives denominator of b(n).
 * @author Gregory Morse
 */
public class A256693 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A256693() {
    super(1, 5, 0, true);
  }
}
