package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319297 Digits of one of the three 7-adic integers 6^(1/3) that is related to A319097.
 * @author Gregory Morse
 */
public class A319297 extends LambdaSequence {

  /** Construct the sequence. */
  public A319297() {
    super(0, HenselRoot.power(7, 1, Z.valueOf(3), 3, Z.valueOf(6), Z.valueOf(1)).digits(0));
  }
}
