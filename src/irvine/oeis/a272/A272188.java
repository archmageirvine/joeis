package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A272188 Triangle with 2*n+1 terms per row, read by rows: the first row is 1 (by decree), following rows contain 0 to 2n+1 but omitting 2n.
 * @author Gregory Morse
 */
public class A272188 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A272188() {
    super(0, 0, 1, 0, n -> 2 * n, (n, k) -> Z.valueOf(k == 2 * n ? k + 1 : k));
  }
}
