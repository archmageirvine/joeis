package irvine.oeis.a325;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325484 One of the four successive approximations up to 5^n for the 5-adic integer 6^(1/4). This is the 1 (mod 5) case (except for n = 0).
 * case (except for n = 0).
 * @author Gregory Morse
 */
public class A325484 extends LambdaSequence {

  /** Construct the sequence. */
  public A325484() {
    super(0, HenselRoot.power(5, 1, Z.valueOf(1), 4, Z.valueOf(6), Z.valueOf(1)).approximants());
  }
}
