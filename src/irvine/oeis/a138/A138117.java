package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A138117 Triangle read by rows: row n lists the first 2n-1 prime numbers.
 * @author Gregory Morse
 */
public class A138117 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A138117() {
    super(1, 1, 1, 1, n -> 2 * n - 1, (n, k) -> Functions.PRIME.z(k));
  }
}
