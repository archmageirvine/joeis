package irvine.oeis.a088;

import irvine.math.z.Z;

/**
 * A088739 Smallest semiprime divisor of n-th composite number.
 * @author Gregory Morse
 */
public class A088739 extends A088738 {

  /** Construct the sequence. */
  public A088739() {
    super(Z::min);
  }
}
