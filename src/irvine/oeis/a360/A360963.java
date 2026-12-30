package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A360963 Triangle T(n, k), n &gt; 0, k = 0..n-1, read by rows: T(n, k) is the least e &gt; 0 such that the binary expansions of n^e and k^e have different lengths.
 * @author Gregory Morse
 */
public class A360963 extends LambdaTriangle {

  static int firstDifference(final int n, final int k) {
    Z x = Z.valueOf(n);
    Z y = Z.valueOf(k);
    int power = 1;
    while (x.bitLength() == y.bitLength()) {
      x = x.multiply(n);
      y = y.multiply(k);
      ++power;
    }
    return power;
  }

  /** Construct the sequence. */
  public A360963() {
    super(1, 1, 0, (n, k) -> Z.valueOf(firstDifference(n, k)));
  }
}
