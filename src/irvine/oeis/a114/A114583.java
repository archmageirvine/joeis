package irvine.oeis.a114;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A114583 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n and having k UHD's, where U=(1,1),H=(1,0),D=(1,-1) (0&lt;=k&lt;=floor(n/3)).
 * @author Gregory Morse
 */
public class A114583 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A114583() {
    super(0, Mode.MOTZKIN, Statistic.UHD, 0, 0, n -> n / 3);
  }
}
