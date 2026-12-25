package irvine.oeis.a225;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A225145 Square array read by downwards antidiagonals: T(n,k) = 1 if k mod (n+1) &gt; 0, T(n,k) = 0 if k mod (n+1) = 0.
 * @author Gregory Morse
 */
public class A225145 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A225145() {
    super(1, 1, 1, -1, (n, k) -> Z.ONE.subtract(new Q(k, Z.valueOf(n).add(1)).floor()).add(new Q(Z.valueOf(k).subtract(1), Z.valueOf(n).add(1)).floor()));
  }
}
