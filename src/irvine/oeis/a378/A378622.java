package irvine.oeis.a378;

import irvine.oeis.a000.A000009;
import irvine.oeis.triangle.DifferenceTriangle;

/**
 * A378622 Array read by antidiagonals downward where A(n,k) is the n-th term of the k-th differences of the strict partition numbers A000009.
 * @author Gregory Morse
 */
public class A378622 extends DifferenceTriangle {

  /** Construct the sequence. */
  public A378622() {
    super(0, new A000009());
  }
}
