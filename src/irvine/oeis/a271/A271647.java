package irvine.oeis.a271;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A271647 Irregular triangle read by rows: the natural numbers from right to left.
 * @author Gregory Morse
 */
public class A271647 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A271647() {
    super(1, 2, 1, 1, n -> n / 2, (n, k) -> Z.valueOf((n - 1L) * (n - 1) / 4 + n / 2 - k + 1));
  }
}
