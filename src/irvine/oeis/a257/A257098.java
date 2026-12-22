package irvine.oeis.a257;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A257098 From square root of the inverse of Riemann zeta function: form Dirichlet series Sum b(n)/n^x whose square is 1/zeta; sequence gives numerator of b(n).
 * @author Gregory Morse
 */
public class A257098 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A257098() {
    super(-1, 2, 0, false);
  }
}
