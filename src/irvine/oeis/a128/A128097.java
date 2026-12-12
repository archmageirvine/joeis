package irvine.oeis.a128;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A128097 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n and having k steps that touch the x-axis (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A128097 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A128097() {
    super(1, Mode.MOTZKIN, Statistic.TOUCH, 1, 1, n -> n);
  }
}
