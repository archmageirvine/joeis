package irvine.oeis.a321;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321077 One of the two successive approximations up to 11^n for 11-adic integer sqrt(5). Here the 7 (mod 11) case (except for n = 0).
 * (except for n = 0).
 * @author Gregory Morse
 */
public class A321077 extends LambdaSequence {

  /** Construct the sequence. */
  public A321077() {
    super(0, HenselRoot.power(11, 1, Z.valueOf(7), 2, Z.valueOf(5), Z.valueOf(1)).approximants());
  }
}
