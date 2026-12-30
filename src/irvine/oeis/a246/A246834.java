package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A246834 A(n,k) is the concatenation of n and k*n in binary; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A246834 extends LambdaTable {

  /** Construct the sequence. */
  public A246834() {
    super(0, 0, d -> new Integer[] {0, d}, (d, n) -> {
      final Z product = Z.valueOf(n).multiply(d - n);
      return Z.valueOf(n).shiftLeft(product.bitLength()).add(product);
    });
  }
}
