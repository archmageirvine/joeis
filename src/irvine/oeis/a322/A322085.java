package irvine.oeis.a322;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322085 One of the two successive approximations up to 13^n for the 13-adic integer sqrt(3). Here the 4 (mod 13) case (except for n = 0).
 * case (except for n = 0).
 * @author Gregory Morse
 */
public class A322085 extends LambdaSequence {

  /** Construct the sequence. */
  public A322085() {
    super(0, HenselRoot.power(13, 1, Z.valueOf(4), 2, Z.valueOf(3), Z.valueOf(1)).approximants());
  }
}
