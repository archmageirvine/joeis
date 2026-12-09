package irvine.oeis.a327;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327303 One of the two successive approximations up to 5^n for the 5-adic integer sqrt(-9). This is the 4 (mod 5) case (except for n = 0).
 * case (except for n = 0).
 * @author Gregory Morse
 */
public class A327303 extends LambdaSequence {

  /** Construct the sequence. */
  public A327303() {
    super(0, HenselRoot.power(5, 1, Z.valueOf(4), 2, Z.valueOf(-9), Z.valueOf(1)).approximants());
  }
}
