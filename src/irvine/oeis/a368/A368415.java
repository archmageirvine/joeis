package irvine.oeis.a368;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A368415 Array read by ascending antidiagonals. A(n, k) = floor((n^k + 3)*(n/(2*n + 2))).
 * @author Gregory Morse
 */
public class A368415 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A368415() {
    super(1, 1, 1, 1, (n, k) -> new Q(Z.valueOf(n).pow(k).add(3)).multiply(new Q(n, Z.TWO.multiply(n).add(2))).floor());
  }
}
