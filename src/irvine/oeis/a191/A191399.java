package irvine.oeis.a191;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A191399 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths of semilength n having k peak plateaux.
 * @author Gregory Morse
 */
public class A191399 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A191399() {
    super(Mode.DISPERSED, Statistic.PLATEAUX, n -> n / 4);
  }
}
