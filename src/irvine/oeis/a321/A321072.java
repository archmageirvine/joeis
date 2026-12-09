package irvine.oeis.a321;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321072 One of the two successive approximations up to 11^n for the 11-adic integer sqrt(3). Here the 5 (mod 11) case (except for n = 0).
 * case (except for n = 0).
 * @author Gregory Morse
 */
public class A321072 extends LambdaSequence {

  /** Construct the sequence. */
  public A321072() {
    super(0, HenselRoot.power(11, 1, Z.valueOf(5), 2, Z.valueOf(3), Z.valueOf(1)).approximants());
  }
}
