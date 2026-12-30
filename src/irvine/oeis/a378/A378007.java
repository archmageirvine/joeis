package irvine.oeis.a378;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A378007 Square table read by descending antidiagonals: T(n,k) = A378006(k*n+1,k).
 * @author Gregory Morse
 */
public class A378007 extends LambdaTriangle {

  /** Construct the sequence. */
  public A378007() {
    super(0, (n, k) -> A378006.coefficient((n - k + 1L) * k + 1, n - k + 1L));
  }
}
