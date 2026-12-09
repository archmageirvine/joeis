package irvine.oeis.a271;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A271222 One of the two successive approximations up to 3^n for the 3-adic integer sqrt(-2). These are the numbers congruent to 2 mod 3 (except for the initial 0).
 * congruent to 2 mod 3 (except for the initial 0).
 * @author Gregory Morse
 */
public class A271222 extends LambdaSequence {

  /** Construct the sequence. */
  public A271222() {
    super(0, HenselRoot.power(3, 1, Z.valueOf(2), 2, Z.valueOf(-2), Z.valueOf(1)).approximants());
  }
}
