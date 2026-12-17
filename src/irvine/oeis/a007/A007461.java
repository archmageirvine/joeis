package irvine.oeis.a007;

import irvine.math.z.Z;

/**
 * A007461 Shifts left under AND-convolution with itself.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A007461 extends A007460 {

  /** Construct the sequence. */
  public A007461() {
    super(Z.ONE, Z::and);
  }
}
