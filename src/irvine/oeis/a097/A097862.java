package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097862 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n and height k (n&gt;=0, k&gt;=0).
 * @author Gregory Morse
 */
public class A097862 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097862() {
    super(0, Mode.MOTZKIN, Statistic.MAX_HEIGHT, 0, 0, n -> n / 2);
  }
}
