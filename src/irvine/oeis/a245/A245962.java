package irvine.oeis.a245;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A245962 Triangle read by rows: T(n,k) is the number of induced subgraphs of the Lucas cube Lambda(n) that are isomorphic to the hypercube Q(k).
 * @author Gregory Morse
 */
public class A245962 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A245962() {
    super(0, 0, 0,
      new int[][] {{0, 0, 1}, {2, 0, 1}, {2, 1, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {2, 0, -1}, {2, 1, -1}});
  }
}
