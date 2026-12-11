package irvine.oeis.a114;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A114581 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n having k UDH's starting at level 0 (U=(1,1),H=(1,0),D=(1,-1)).
 * @author Gregory Morse
 */
public class A114581 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A114581() {
    super(0, Mode.MOTZKIN, Statistic.BASE_UDH, 0, 0, n -> n / 3);
  }
}
