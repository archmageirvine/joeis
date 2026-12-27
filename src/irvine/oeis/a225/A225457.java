package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225457 10-adic integer x such that x^9 = 7.
 * @author Gregory Morse
 */
public class A225457 extends LambdaSequence {

  /** Construct the sequence. */
  public A225457() {
    super(0, HenselRoot.power(10, 1, Z.SEVEN, 9, Z.SEVEN, Z.ONE).digits(0));
  }
}
