package irvine.oeis.a104;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A104544 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n having k HH's, where H = (1,0).
 * @author Gregory Morse
 */
public class A104544 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A104544() {
    super(0, Mode.MOTZKIN, Statistic.FLAT_PAIR, 0, 0, n -> n);
  }
}
