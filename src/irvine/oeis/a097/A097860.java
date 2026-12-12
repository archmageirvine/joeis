package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097860 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n with k peaks (n&gt;=0, 0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A097860 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097860() {
    super(0, Mode.MOTZKIN, Statistic.PEAK, 0, 0, n -> n / 2);
  }
}
