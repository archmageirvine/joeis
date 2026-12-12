package irvine.oeis.a114;

import irvine.oeis.base.HorizontalPathTriangle;

/**
 * A114691 Triangle read by rows: T(n,k) is the number of hill-free Schroeder paths of length 2n that have k weak ascents (1&lt;=k&lt;=n-1 for n&gt;=2; k=1 for n=1). A Schroeder path of length 2n is a lattice path from (0,0) to (2n,0) consisting of U=(1,1), D=(1,-1) and H=(2,0) steps and never going below the x-axis. A hill is a peak at height 1. A weak ascent in a Schroeder path is a maximal sequence of consecutive U and H steps.
 * @author Gregory Morse
 */
public class A114691 extends HorizontalPathTriangle {

  /** Construct the sequence. */
  public A114691() {
    super(1, Mode.HILL_FREE_SCHROEDER, Statistic.WEAK_ASCENT, 1, 1, n -> Math.max(1, n - 1));
  }
}
