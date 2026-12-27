package irvine.oeis.a278;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A278986 Array read by antidiagonals downwards: T(b,n) = number of words of length n over an alphabet of size b that are in standard order and which have the property that at least one letter is repeated.
 * @author Gregory Morse
 */
public class A278986 extends LambdaArray {

  /** Construct the sequence. */
  public A278986() {
    super(1, 1, 1, -1, (b, n) -> {
      Z sum = n <= b ? Z.NEG_ONE : Z.ZERO;
      for (int k = 1; k <= Math.min(b, n); ++k) {
        sum = sum.add(Functions.STIRLING2.z(n, k));
      }
      return sum;
    });
  }
}
