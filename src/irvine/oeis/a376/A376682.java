package irvine.oeis.a376;

import irvine.oeis.a008.A008578;
import irvine.oeis.triangle.DifferenceTriangle;

/**
 * A376682 Array read by antidiagonals downward where A(n,k) is the n-th term of the k-th differences of the noncomposite numbers (A008578).
 * @author Gregory Morse
 */
public class A376682 extends DifferenceTriangle {

  /** Construct the sequence. */
  public A376682() {
    super(0, new A008578());
  }
}
