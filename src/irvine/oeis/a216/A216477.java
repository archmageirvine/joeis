package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A216477 The sequence of the parts in the partition binary diagram represented as an array.
 * @author Gregory Morse
 */
public class A216477 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A216477() {
    super(1, 1, 1, 0, n -> n / 2, (n, k) -> Z.valueOf(k == 0 ? n : n / 2 - k + 1));
  }
}
