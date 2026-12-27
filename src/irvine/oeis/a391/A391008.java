package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A391008 Triangle read by rows: T(n, k) = [x^k] Sum_{j=0..n} FallingFactorial(n, j)*RisingFactorial(x, j).
 * @author Gregory Morse
 */
public class A391008 extends LambdaTriangle {

  /** Construct the sequence. */
  public A391008() {
    super(0, (n, k) -> Integers.SINGLETON.sum(k, n, j -> Functions.FALLING_FACTORIAL.z(n, j).multiply(Functions.STIRLING1.z(j, k).abs())));
  }
}
