package irvine.oeis.a322;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322559 One of the two successive approximations up to 17^n for 17-adic integer sqrt(2). This is the 6 (mod 17) case (except for n = 0).
 * case (except for n = 0).
 * @author Gregory Morse
 */
public class A322559 extends LambdaSequence {

  /** Construct the sequence. */
  public A322559() {
    super(0, HenselRoot.power(17, 1, Z.valueOf(6), 2, Z.valueOf(2), Z.valueOf(1)).approximants());
  }
}
