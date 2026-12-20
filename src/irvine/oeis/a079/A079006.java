package irvine.oeis.a079;

import irvine.oeis.a029.A029840;

/**
 * A079006 Expansion of q^(-1/4) * (eta(q) * eta(q^4)^2 / eta(q^2)^3)^2 in powers of q.
 * @author Sean A. Irvine
 */
public class A079006 extends A029840 {

  @Override
  protected int power() {
    return -2;
  }
}
