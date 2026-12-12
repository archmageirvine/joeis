package irvine.oeis.a114;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A114692 Triangle read by rows: T(n,k) is the number of hill-free Schroeder paths of length 2n that have k returns to the x-axis (0&lt;=k&lt;=floor(n/2)). A Schroeder path of length 2n is a lattice path from (0,0) to (2n,0) consisting of U=(1,1), D=(1,-1) and H=(2,0) steps and never going below the x-axis. A hill is a peak at height 1.
 * @author Gregory Morse
 */
public class A114692 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A114692() {
    super(0, Mode.HILL_FREE_SCHROEDER, Statistic.RETURN, 0, 0, n -> n / 2);
  }
}
