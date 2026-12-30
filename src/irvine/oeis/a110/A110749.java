package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A110749 Triangle read by rows with the n-th row containing the first n multiples of n with digits reversed.
 * @author Gregory Morse
 */
public class A110749 extends LambdaTriangle {

  /** Construct the sequence. */
  public A110749() {
    super(1, 1, 1, (n, k) -> Functions.REVERSE.z((long) n * k));
  }
}
