package irvine.oeis.a245;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A245964 Triangle read by rows: T(n,k) is the number of maximal hypercubes Q(p) in the Lucas cube Lambda(n) (i.e., Q(p) is an induced subgraph of Lambda(n) that is not a subgraph of a subgraph of Lambda(n) that is isomorphic to the hypercube Q(p+1)).
 * @author Gregory Morse
 */
public class A245964 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A245964() {
    super(0, 0, 0,
      new int[][] {{0, 0, 1}, {1, 0, 1}, {2, 1, 1}, {3, 1, 1}, {4, 1, -1}},
      new int[][] {{0, 0, 1}, {2, 1, -1}, {3, 1, -1}});
  }
}
