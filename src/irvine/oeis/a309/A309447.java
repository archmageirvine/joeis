package irvine.oeis.a309;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309447 Coefficients in 7-adic expansion of 4^(1/5).
 * @author Gregory Morse
 */
public class A309447 extends LambdaSequence {

  /** Construct the sequence. */
  public A309447() {
    super(0, HenselRoot.power(7, 1, Z.TWO, 5, Z.FOUR, Z.ONE).digits(0));
  }
}
