package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A398480 Triangle read by rows: T(n, k) = Sum_{i=0..n-k} RisingFactorial(i + 1, n - i - k) * n^(n - i).
 * @author Gregory Morse
 */
public class A398480 extends LambdaTriangle {

  /** Construct the sequence. */
  public A398480() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, n - k, i -> Functions.RISING_FACTORIAL.z(i + 1, n - i - k).multiply(Z.valueOf(n).pow(n - i))));
  }
}
