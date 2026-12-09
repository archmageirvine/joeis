package irvine.oeis.a181;

import irvine.oeis.triangle.BoundedColumnGeneratingFunctionTriangle;

/**
 * A181307 Triangle read by rows: T(n,k) is the number of 2-compositions of n having k columns with only nonzero entries (0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A181307 extends BoundedColumnGeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A181307() {
    super(new long[] {1, -2, 0, 1}, new long[] {1, -4, 0, 3, -1}, n -> n / 2);
  }
}
