package irvine.oeis.a401;

import irvine.oeis.triangle.StridedBoardTriangle;

/**
 * A401746 Triangle read by rows: for n&gt;0 and 0&lt;=k&lt;=n, T(n,k) is the number of circular (n+k)-bit strings with k 1's that, when circularly shifted by 5 bits, do not have any coincident 1's when placed over the original bit string.
 * @author Gregory Morse
 */
public class A401746 extends StridedBoardTriangle {

  /** Construct the sequence. */
  public A401746() {
    super(5, 2, true);
  }
}
