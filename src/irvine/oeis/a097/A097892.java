package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097892 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n and having k peaks at even height.
 * @author Gregory Morse
 */
public class A097892 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097892() {
    super(0, Mode.MOTZKIN, Statistic.EVEN_PEAK, 0, 0, n -> Math.max(0, n / 2 - 1));
  }
}
