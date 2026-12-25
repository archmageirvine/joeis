package irvine.oeis.a350;

import irvine.oeis.triangle.StridedBoardTriangle;

/**
 * A350111 Triangle read by rows: T(n,k) is the number of tilings of an (n+k)-board using k (1,3)-fences and n-k squares.
 * @author Gregory Morse
 */
public class A350111 extends StridedBoardTriangle {

  /** Construct the sequence. */
  public A350111() {
    super(4, 2, false);
  }
}
