package irvine.oeis.a377;

import irvine.oeis.a013.A013929;
import irvine.oeis.triangle.DifferenceTriangle;

/**
 * A377046 Array read by downward antidiagonals where A(n,k) is the n-th term of the k-th differences of nonsquarefree numbers.
 * @author Gregory Morse
 */
public class A377046 extends DifferenceTriangle {

  /** Construct the sequence. */
  public A377046() {
    super(0, new A013929());
  }
}
