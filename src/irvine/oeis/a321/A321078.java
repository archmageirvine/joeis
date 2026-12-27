package irvine.oeis.a321;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321078 Digits of one of the two 11-adic integers sqrt(5).
 * @author Gregory Morse
 */
public class A321078 extends LambdaSequence {

  /** Construct the sequence. */
  public A321078() {
    super(0, HenselRoot.power(11, 1, Z.FOUR, 2, Z.FIVE, Z.ONE).digits(0));
  }
}
