package irvine.oeis.a325;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325486 One of the four successive approximations up to 5^n for the 5-adic integer 6^(1/4). This is the 3 (mod 5) case (except for n = 0).
 * @author Gregory Morse
 */
public class A325486 extends LambdaSequence {

  /** Construct the sequence. */
  public A325486() {
    super(0, HenselRoot.power(5, 1, Z.THREE, 4, Z.SIX, Z.ONE).approximants());
  }
}
