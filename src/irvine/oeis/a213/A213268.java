package irvine.oeis.a213;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A213268 Denominators of the Inverse semi-binomial transform of A001477(n) read downwards antidiagonals.
 * @author Gregory Morse
 */
public class A213268 extends LambdaArray {

  /** Construct the sequence. */
  public A213268() {
    super(0, (n, k) -> new Q(Z.valueOf(k + 2L * n), Z.ONE.shiftLeft(n)).den());
  }
}
