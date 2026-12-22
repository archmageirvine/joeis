package irvine.oeis.a256;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A256689 From third root of Riemann zeta function: form Dirichlet series Sum b(n)/n^x whose cube is zeta function; sequence gives denominator of b(n).
 * @author Gregory Morse
 */
public class A256689 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A256689() {
    super(1, 3, 0, true);
  }
}
