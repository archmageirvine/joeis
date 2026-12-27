package irvine.oeis.a095;

import irvine.oeis.a000.A000040;
import irvine.oeis.triangle.DifferenceTriangle;

/**
 * A095195 T(n,0) = prime(n), T(n,k) = T(n,k-1)-T(n-1,k-1), 0&lt;=k&lt;n, triangle read by rows.
 * @author Gregory Morse
 */
public class A095195 extends DifferenceTriangle {

  /** Construct the sequence. */
  public A095195() {
    super(1, new A000040());
  }
}
