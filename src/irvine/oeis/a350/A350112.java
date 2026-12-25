package irvine.oeis.a350;

import irvine.oeis.triangle.StridedBoardTriangle;

/**
 * A350112 Triangle read by rows: T(n,k) is the number of tilings of an (n+k)-board using k (1,4)-fences and n-k squares.
 * @author Gregory Morse
 */
public class A350112 extends StridedBoardTriangle {

  /** Construct the sequence. */
  public A350112() {
    super(5, 2, false);
  }
}
