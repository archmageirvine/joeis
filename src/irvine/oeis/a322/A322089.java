package irvine.oeis.a322;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322089 One of the two successive approximations up to 13^n for the 13-adic integer sqrt(-3). Here the 6 (mod 13) case (except for n = 0).
 * case (except for n = 0).
 * @author Gregory Morse
 */
public class A322089 extends LambdaSequence {

  /** Construct the sequence. */
  public A322089() {
    super(0, HenselRoot.power(13, 1, Z.valueOf(6), 2, Z.valueOf(-3), Z.valueOf(1)).approximants());
  }
}
