package irvine.oeis.a306;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A306553 Expansion of the 10-adic cube root of -1/11, that is, the 10-adic integer solution to x^3 = -1/11.
 * @author Gregory Morse
 */
public class A306553 extends LambdaSequence {

  /** Construct the sequence. */
  public A306553() {
    super(1, HenselRoot.power(10, 1, Z.valueOf(9), 3, Z.valueOf(-1), Z.valueOf(11)).digits(1));
  }
}
