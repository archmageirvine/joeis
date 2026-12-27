package irvine.oeis.a175;

import irvine.oeis.a000.A000041;
import irvine.oeis.triangle.DifferenceTriangle;
import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A175804 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals: A(n,k) is the n-th term of the k-th differences of partition numbers A000041.
 * @author Gregory Morse
 */
public class A175804 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A175804() {
    super(new DifferenceTriangle(0, new A000041()));
  }
}
