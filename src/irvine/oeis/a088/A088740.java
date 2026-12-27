package irvine.oeis.a088;

import irvine.math.z.Z;

/**
 * A088740 Greatest semiprime divisor of n-th composite number.
 * @author Gregory Morse
 */
public class A088740 extends A088738 {

  /** Construct the sequence. */
  public A088740() {
    super(Z::max);
  }
}
