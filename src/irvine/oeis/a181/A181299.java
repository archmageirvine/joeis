package irvine.oeis.a181;

import irvine.oeis.triangle.BoundedColumnGeneratingFunctionTriangle;

/**
 * A181299 Triangle read by rows: T(n,k) is the number of 2-compositions of n having k columns in which the top entry is equal to the bottom entry (0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A181299 extends BoundedColumnGeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A181299() {
    super(new long[] {1, -1, 0, -1, 0, 0, 1}, new long[] {1, -3, 0, -1, -1, 0, 1, 1}, n -> n / 2);
  }
}
