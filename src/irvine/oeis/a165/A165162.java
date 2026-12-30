package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A165162 Triangle T(n,m) with 2*n-1 entries per row, read by rows: the first n entries count down from n to 1, the remaining n-1 entries down from n-1 to 1.
 * @author Gregory Morse
 */
public class A165162 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A165162() {
    super(1, 1, 1, 1, n -> 2 * n - 1, (n, k) -> Z.valueOf(k <= n ? n + 1 - k : 2 * n - k));
  }
}
