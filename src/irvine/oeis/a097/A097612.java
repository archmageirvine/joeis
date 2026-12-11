package irvine.oeis.a097;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A097612 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n having k returns (i.e., down steps hitting the x-axis).
 * @author Gregory Morse
 */
public class A097612 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A097612() {
    super(0, Mode.MOTZKIN, Statistic.RETURN, 0, 0, n -> n / 2);
  }
}
