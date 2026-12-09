package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319097 One of the three successive approximations up to 7^n for 7-adic integer 6^(1/3). This is the 3 (mod 7) case (except for n = 0).
 * case (except for n = 0).
 * @author Gregory Morse
 */
public class A319097 extends LambdaSequence {

  /** Construct the sequence. */
  public A319097() {
    super(0, HenselRoot.power(7, 1, Z.valueOf(3), 3, Z.valueOf(6), Z.valueOf(1)).approximants());
  }
}
