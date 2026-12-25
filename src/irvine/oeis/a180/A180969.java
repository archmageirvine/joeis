package irvine.oeis.a180;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A180969 Array read by antidiagonals: a(k,n) = natural numbers each repeated 2^k times.
 * @author Gregory Morse
 */
public class A180969 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A180969() {
    super(0, 0, 0, -1, (k, n) -> new Q(n, Z.ONE.shiftLeft(k)).floor());
  }
}
