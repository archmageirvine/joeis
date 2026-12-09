package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319199 One of the three successive approximations up to 7^n for 7-adic integer 6^(1/3). This is the 6 (mod 7) case (except for n = 0).
 * case (except for n = 0).
 * @author Gregory Morse
 */
public class A319199 extends LambdaSequence {

  /** Construct the sequence. */
  public A319199() {
    super(0, HenselRoot.power(7, 1, Z.valueOf(6), 3, Z.valueOf(6), Z.valueOf(1)).approximants());
  }
}
