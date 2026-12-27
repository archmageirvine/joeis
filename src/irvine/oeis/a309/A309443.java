package irvine.oeis.a309;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309443 Coefficients in 5-adic expansion of 4^(1/3).
 * @author Gregory Morse
 */
public class A309443 extends LambdaSequence {

  /** Construct the sequence. */
  public A309443() {
    super(0, HenselRoot.power(5, 1, Z.FOUR, 3, Z.FOUR, Z.ONE).digits(0));
  }
}
