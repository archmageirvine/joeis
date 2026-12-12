package irvine.oeis.a114;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A114576 Triangle read by rows: T(n,k) is number of Motzkin paths of length n having k UH's, where U=(1,1), H=(1,0) (0&lt;=k&lt;=floor(n/3)).
 * @author Gregory Morse
 */
public class A114576 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A114576() {
    super(0, Mode.MOTZKIN, Statistic.UH, 0, 0, n -> n / 3);
  }
}
