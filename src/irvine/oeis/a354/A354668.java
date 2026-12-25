package irvine.oeis.a354;

import irvine.oeis.triangle.StridedBoardTriangle;

/**
 * A354668 Triangle read by rows: T(n,k) is the number of tilings of an (n+2*k) X 1 board using k (1,2;3)-combs and n-k squares.
 * @author Gregory Morse
 */
public class A354668 extends StridedBoardTriangle {

  /** Construct the sequence. */
  public A354668() {
    super(3, 3, false);
  }
}
