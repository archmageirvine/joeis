package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A126571 Triangle where the m-th term in row n is the n-th integer from among those positive integers coprime to m.
 * @author Gregory Morse
 */
public class A126571 extends LambdaTriangle {

  /** Construct the sequence. */
  public A126571() {
    super(1, 1, 1, (n, m) -> {
      long k = 0;
      for (int j = 0; j < n; ++j) {
        do {
          ++k;
        } while (Functions.GCD.l(k, m) > 1);
      }
      return Z.valueOf(k);
    });
  }
}
