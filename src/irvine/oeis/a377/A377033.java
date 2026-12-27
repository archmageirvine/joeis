package irvine.oeis.a377;

import irvine.oeis.a002.A002808;
import irvine.oeis.triangle.DifferenceTriangle;

/**
 * A377033 Array read by antidiagonals downward where A(n,k) is the n-th term of the k-th differences of the composite numbers (A002808).
 * @author Gregory Morse
 */
public class A377033 extends DifferenceTriangle {

  /** Construct the sequence. */
  public A377033() {
    super(0, new A002808());
  }
}
