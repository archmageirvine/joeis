package irvine.oeis.a257;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A257099 From third root of the inverse of Riemann zeta function: form Dirichlet series Sum b(n)/n^x whose cube is 1/zeta; sequence gives numerator of b(n).
 * @author Gregory Morse
 */
public class A257099 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A257099() {
    super(-1, 3, 0, false);
  }
}
