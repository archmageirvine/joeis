package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A249544 Array read by antidiagonals: T(m,n) read in binary is a palindrome with m runs of n ones separated by single zeros.
 * @author Gregory Morse
 */
public class A249544 extends LambdaTable {

  /** Construct the sequence. */
  public A249544() {
    super(1, 1, d -> new Integer[] {1, d}, (d, m) -> {
      final int n = d + 1 - m;
      return Z.ONE.shiftLeft(n).subtract(1).multiply(Z.ONE.shiftLeft((n + 1L) * m).subtract(1).divide(Z.ONE.shiftLeft(n + 1).subtract(1)));
    });
  }
}
