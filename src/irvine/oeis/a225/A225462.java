package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225462 10-adic integer x such that x^9 = 7/9.
 * @author Gregory Morse
 */
public class A225462 extends LambdaSequence {

  /** Construct the sequence. */
  public A225462() {
    super(0, HenselRoot.power(10, 1, Z.THREE, 9, Z.SEVEN, Z.NINE).digits(0));
  }
}
