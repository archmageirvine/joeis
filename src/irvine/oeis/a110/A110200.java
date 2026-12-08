package irvine.oeis.a110;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A110200 Triangle, read by rows, where T(n,k) equals the sum of squares of numbers &lt; 2^n having exactly k ones in their binary expansion.
 * in their binary expansion.
 * @author Gregory Morse
 */
public class A110200 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A110200() {
    super(0, "1,-2,2", "1,-7,-7,14,28,14,-8,-24,-24,-8");
    setOffset(1);
  }
}
