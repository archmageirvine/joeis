package irvine.oeis.a103;

import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A103880 Square array T(n,k) read by antidiagonals: denominators of Stirling numbers of first kind with negative argument S1(-n,k), n,k&gt;=0.
 * @author Gregory Morse
 */
public class A103880 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A103880() {
    super(0, 0, 0, 1, (n, k) -> A103879.stirling(n, k).den());
  }
}
