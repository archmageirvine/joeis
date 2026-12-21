package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.BijectiveNumeration;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A214679 A(n,k) = Fibonacci(n) represented in bijective base-k numeration; square array A(n,k), n&gt;=1, k&gt;=1, read by antidiagonals.
 * @author Gregory Morse
 */
public class A214679 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return BijectiveNumeration.encode(Functions.FIBONACCI.z(n), k);
  }

  /** Construct the sequence. */
  public A214679() {
    super(1);
  }
}
