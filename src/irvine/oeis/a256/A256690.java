package irvine.oeis.a256;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A256690 From fourth root of Riemann zeta function: form Dirichlet series Sum b(n)/n^x whose fourth power is zeta function; sequence gives numerator of b(n).
 * @author Gregory Morse
 */
public class A256690 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A256690() {
    super(1, 4, 0, false);
  }
}
