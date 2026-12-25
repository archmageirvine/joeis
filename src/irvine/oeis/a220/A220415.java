package irvine.oeis.a220;

import irvine.math.q.Q;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A220415 Table T(n,k)= floor(n/k)+ floor(k/n), n,k &gt;0 read by antidiagonals.
 * @author Gregory Morse
 */
public class A220415 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A220415() {
    super(1, 1, 1, 1, (n, k) -> new Q(n, k).floor().add(new Q(k, n).floor()));
  }
}
