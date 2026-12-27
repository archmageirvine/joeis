package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225442 10-adic integer x such that x^7 = -1/3.
 * @author Gregory Morse
 */
public class A225442 extends LambdaSequence {

  /** Construct the sequence. */
  public A225442() {
    super(0, HenselRoot.power(10, 1, Z.SEVEN, 7, Z.NEG_ONE, Z.THREE).digits(0));
  }
}
