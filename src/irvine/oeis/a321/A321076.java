package irvine.oeis.a321;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321076 One of the two successive approximations up to 11^n for 11-adic integer sqrt(5). Here the 4 (mod 11) case (except for n = 0).
 * @author Gregory Morse
 */
public class A321076 extends LambdaSequence {

  /** Construct the sequence. */
  public A321076() {
    super(0, HenselRoot.power(11, 1, Z.FOUR, 2, Z.FIVE, Z.ONE).approximants());
  }
}
