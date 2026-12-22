package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A125199 Triangle read by rows: T(n,k) = 4*n*k - n - k, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A125199 extends LambdaTable {

  /** Construct the sequence. */
  public A125199() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> Z.FOUR.multiply(n).multiply(k).subtract(n).subtract(k));
  }
}
