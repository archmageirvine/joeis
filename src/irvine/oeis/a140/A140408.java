package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A140408 Irregular triangle T(n,k) read by rows: n repetitions of -1 followed by (n+1) repetitions of n+1.
 * @author Gregory Morse
 */
public class A140408 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A140408() {
    super(0, 0, 1, 0, n -> 2 * n, (n, k) -> Z.valueOf(k < n ? -1 : n + 1));
  }
}
