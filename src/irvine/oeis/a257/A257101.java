package irvine.oeis.a257;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A257101 From fifth root of the inverse of Riemann zeta function: form Dirichlet series Sum b(n)/n^x whose fifth power is 1/zeta; sequence gives numerator of b(n).
 * @author Gregory Morse
 */
public class A257101 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A257101() {
    super(-1, 5, 0, false);
  }
}
