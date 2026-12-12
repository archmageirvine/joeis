package irvine.oeis.a348;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A348869 Triangle T(n,c) counting Motzkin Paths of length n with c sections starting with an up-step at level 0.
 * @author Gregory Morse
 */
public class A348869 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A348869() {
    super(2, Mode.INITIAL_UP, Statistic.BASE_UP, 2, 1, n -> n / 2);
  }
}
