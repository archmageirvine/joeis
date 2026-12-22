package irvine.oeis.a256;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A256691 From fourth root of Riemann zeta function: form Dirichlet series Sum b(n)/n^x whose fourth power is zeta function; sequence gives denominator of b(n).
 * @author Gregory Morse
 */
public class A256691 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A256691() {
    super(1, 4, 0, true);
  }
}
