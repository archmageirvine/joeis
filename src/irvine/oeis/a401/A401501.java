package irvine.oeis.a401;

import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A401501 Triangle read by rows: T(n, k) is the number of partitions of the set {1, 2,..., 2*n-k} into n-k nonempty lists, such that the smallest element of each list is not in the initial position. The lists themselves are unordered.
 * @author Gregory Morse
 */
public class A401501 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A401501() {
    super(new A401502());
  }
}
