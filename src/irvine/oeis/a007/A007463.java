package irvine.oeis.a007;

import irvine.math.z.Z;

/**
 * A007463 Shifts left under lcm-convolution with itself.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A007463 extends A007460 {

  /** Construct the sequence. */
  public A007463() {
    super(Z.ONE, Z::lcm);
  }
}
