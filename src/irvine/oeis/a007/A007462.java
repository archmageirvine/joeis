package irvine.oeis.a007;

import irvine.math.z.Z;

/**
 * A007462 Shifts left under XOR-convolution with itself.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A007462 extends A007460 {

  /** Construct the sequence. */
  public A007462() {
    super(Z.ZERO, Z::xor);
  }
}
