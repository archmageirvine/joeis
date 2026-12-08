package irvine.oeis.a306;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A306554 Expansion of the 10-adic cube root of 1/13, that is, the 10-adic integer solution to x^3 = 1/13.
 * @author Gregory Morse
 */
public class A306554 extends LambdaSequence {

  /** Construct the sequence. */
  public A306554() {
    super(1, HenselRoot.power(10, 1, Z.valueOf(3), 3, Z.valueOf(1), Z.valueOf(13)).digits(1));
  }
}
