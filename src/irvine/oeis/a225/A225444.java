package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225444 10-adic integer x such that x^7 = 3.
 * @author Gregory Morse
 */
public class A225444 extends LambdaSequence {

  /** Construct the sequence. */
  public A225444() {
    super(0, HenselRoot.power(10, 1, Z.SEVEN, 7, Z.THREE, Z.ONE).digits(0));
  }
}
