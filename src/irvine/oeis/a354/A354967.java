package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A354967 Square array A(n, k), n &gt; 0, k &gt;= 0, read by antidiagonals upwards; A(n, k) is the image of n after k iterates of the prime function (A000040).
 * @author Gregory Morse
 */
public class A354967 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A354967() {
    super(1, 1, 0, 1, (n, k) -> {
      Z t = Z.valueOf(n);
      for (int j = 0; j < k; ++j) {
        t = Functions.PRIME.z(t);
      }
      return t;
    });
  }
}
