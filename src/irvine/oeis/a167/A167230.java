package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A167230
 * @author Gregory Morse
 */
public class A167230 extends LambdaTriangle {

  /** Construct the sequence. */
  public A167230() {
    super(0, (n, k) -> (n & k) == k ? Functions.BELL.z(Integer.bitCount(n - k)) : Z.ZERO);
  }
}
