package irvine.oeis.a256;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A256688 From third root of Riemann zeta function: form Dirichlet series Sum b(n)/n^x whose cube is zeta function; sequence gives numerator of b(n).
 * @author Gregory Morse
 */
public class A256688 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A256688() {
    super(1, 3, 0, false);
  }
}
