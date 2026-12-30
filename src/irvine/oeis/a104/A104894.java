package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A104894 Binary array, related to the Thue-Morse sequence A010060, read by downward antidiagonals.
 * @author Gregory Morse
 */
public class A104894 extends LambdaTriangle {

  /** Construct the sequence. */
  public A104894() {
    super(0, 0, 0, (n, k) -> Functions.THUE_MORSE.z(k >= 30 ? n - k : (n - k) & ((1 << (k + 1)) - 1)));
  }
}
