package irvine.oeis.a181;

import irvine.oeis.triangle.BoundedColumnGeneratingFunctionTriangle;

/**
 * A181327 Triangle read by rows: T(n,k) is the number of 2-compositions of n having k columns with an even sum (0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A181327 extends BoundedColumnGeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A181327() {
    super(new long[] {1, 0, 0, -2, 0, 0, 0, 0, 0, 0, 1}, new long[] {1, -2, 0, -2, -3, 0, 0, 0, 0, 0, 1, 1}, n -> n / 2);
  }
}
