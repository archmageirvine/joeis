package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A239631 Triangular array read by rows: T(n,k) is the number of parts equal to k over all palindromic compositions of n, n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A239631 extends LambdaTriangle {

  /** Construct the sequence. */
  public A239631() {
    super(1, 1, 1, (n, k) -> {
      final int m = n / 2 - k;
      final Z pairs = m < 0 ? Z.ZERO : Z.valueOf(m + 2).shiftLeft(m);
      return ((n - k) & 1) == 0 ? pairs.add(Z.ONE.shiftLeft(Math.max(0, (n - k) / 2 - 1))) : pairs;
    });
  }
}
