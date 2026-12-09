package irvine.oeis.a320;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A320915 One of the three successive approximations up to 13^n for 13-adic integer 5^(1/3). This is the 8 (mod 13) case (except for n = 0).
 * case (except for n = 0).
 * @author Gregory Morse
 */
public class A320915 extends LambdaSequence {

  /** Construct the sequence. */
  public A320915() {
    super(0, HenselRoot.power(13, 1, Z.valueOf(8), 3, Z.valueOf(5), Z.valueOf(1)).approximants());
  }
}
