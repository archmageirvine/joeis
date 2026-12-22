package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A119789 T(n, k) = floor(log_{goldenratio}(Fibonacci(n)*Fibonacci(k))), with T(n, k) = 0 for n &lt; 3, T(n, 0) = n-2 for n &gt; 2, triangle read by rows.
 * @author Gregory Morse
 */
public class A119789 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A119789() {
    super(0, 0, 0, (n, k) ->
      (Z.valueOf(n).compareTo(Z.THREE) < 0) ? Z.ZERO : ((Z.valueOf(k)
        .compareTo(Z.TWO) < 0) ? Z.valueOf(n).subtract(2) : Z.valueOf(n).add(k).subtract(4)));
  }
}
