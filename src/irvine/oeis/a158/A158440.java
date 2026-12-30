package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A158440 Triangle T(n,k) read by rows: row n contains n times n+1 followed by n 1's.
 * @author Gregory Morse
 */
public class A158440 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A158440() {
    super(1, 1, 1, 1, n -> 2 * n, (n, k) -> Z.valueOf(k <= n ? n + 1 : 1));
  }
}
