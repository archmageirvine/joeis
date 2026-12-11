package irvine.oeis.a348;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A348840 Triangle T(n,h) read by rows: The number of Motzkin Paths of n&gt;=2 steps that start with an Up step and touch the horizontal axis h&gt;=1 times afterwards.
 * @author Gregory Morse
 */
public class A348840 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A348840() {
    super(2, Mode.INITIAL_UP, Statistic.GROUND_CONTACT, 2, 1, n -> n - 1);
  }
}
