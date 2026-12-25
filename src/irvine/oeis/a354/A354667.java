package irvine.oeis.a354;

import irvine.oeis.triangle.StridedBoardTriangle;

/**
 * A354667 Triangle read by rows: T(n,k) is the number of tilings of an (n+4*k) X 1 board using k (1,1;5)-combs and n-k squares.
 * @author Gregory Morse
 */
public class A354667 extends StridedBoardTriangle {

  /** Construct the sequence. */
  public A354667() {
    super(2, 5, false);
  }
}
