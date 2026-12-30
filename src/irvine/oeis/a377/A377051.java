package irvine.oeis.a377;

import irvine.oeis.a000.A000961;
import irvine.oeis.triangle.DifferenceTriangle;

/**
 * A377051 Array read by antidiagonals downward where A(n,k) is the n-th term of the k-th differences of the powers of primes.
 * @author Gregory Morse
 */
public class A377051 extends DifferenceTriangle {

  /** Construct the sequence. */
  public A377051() {
    super(0, new A000961());
  }
}
