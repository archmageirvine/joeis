package irvine.oeis.a110;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A110220 Triangle read by rows: T(n,k) (0 &lt;= k &lt;= floor(n/2)) is the number of lattice paths from (0,0) to (2n,0) consisting of steps U=(1,1), D=(1,-1), H=(2,0), never going below the x-axis (i.e., Schroeder paths) and having k UH's.
 * @author Gregory Morse
 */
public class A110220 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A110220() {
    super(0, Mode.SCHROEDER, Statistic.UH, 0, 0, n -> n / 2);
  }
}
