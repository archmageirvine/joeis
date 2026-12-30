package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000111;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A385896 Array read by ascending antidiagonals: A(n, k) = k! * [x^k] (1 - sin(n*x))^(-1/n) for n &gt; 0, A(0, k) = 1.
 * @author Gregory Morse
 */
public class A385896 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A385896() {
    super(0, 0, 0, 1, (n, k) -> {
      // The logarithmic derivative is sec(nx) + tan(nx).
      final A000111 zigzag = new A000111();
      final Z[] d = new Z[k];
      final Z[] a = new Z[k + 1];
      a[0] = Z.ONE;
      for (int j = 0; j < k; ++j) {
        d[j] = zigzag.next().multiply(Z.valueOf(n).pow(j));
        Z t = Z.ZERO;
        for (int i = 0; i <= j; ++i) {
          t = t.add(Functions.BINOMIAL.z(j, i).multiply(d[i]).multiply(a[j - i]));
        }
        a[j + 1] = t;
      }
      return a[k];
    });
  }
}
