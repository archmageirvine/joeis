package irvine.oeis.a271;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A271223 Digits of one of the two 3-adic integers sqrt(-2).
 * @author Gregory Morse
 */
public class A271223 extends LambdaSequence {

  /** Construct the sequence. */
  public A271223() {
    super(0, HenselRoot.power(3, 1, Z.valueOf(1), 2, Z.valueOf(-2), Z.valueOf(1)).digits(0));
  }
}
