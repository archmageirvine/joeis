package irvine.oeis.a377;

import irvine.oeis.a005.A005117;
import irvine.oeis.triangle.DifferenceTriangle;

/**
 * A377038 Array read by antidiagonals downward where A(n,k) is the n-th term of the k-th differences of the squarefree numbers.
 * @author Gregory Morse
 */
public class A377038 extends DifferenceTriangle {

  /** Construct the sequence. */
  public A377038() {
    super(0, new A005117());
  }
}
