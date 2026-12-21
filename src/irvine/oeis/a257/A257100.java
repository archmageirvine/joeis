package irvine.oeis.a257;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A257100 From fourth root of the inverse of Riemann zeta function: form Dirichlet series Sum b(n)/n^x whose fourth power is 1/zeta; sequence gives numerator of b(n).
 * @author Gregory Morse
 */
public class A257100 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A257100() {
    super(-1, 4, 0, false);
  }
}
