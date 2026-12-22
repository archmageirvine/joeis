package irvine.oeis.a256;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A256692 From fifth root of Riemann zeta function: form Dirichlet series Sum b(n)/n^x whose fifth power is zeta function; sequence gives numerator of b(n).
 * @author Gregory Morse
 */
public class A256692 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A256692() {
    super(1, 5, 0, false);
  }
}
