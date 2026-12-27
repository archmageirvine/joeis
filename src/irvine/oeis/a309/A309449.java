package irvine.oeis.a309;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309449 Coefficients in 7-adic expansion of 6^(1/5).
 * @author Gregory Morse
 */
public class A309449 extends LambdaSequence {

  /** Construct the sequence. */
  public A309449() {
    super(0, HenselRoot.power(7, 1, Z.SIX, 5, Z.SIX, Z.ONE).digits(0));
  }
}
