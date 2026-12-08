package irvine.oeis.a309;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309445 Coefficients in 7-adic expansion of 2^(1/5).
 * @author Gregory Morse
 */
public class A309445 extends LambdaSequence {

  /** Construct the sequence. */
  public A309445() {
    super(0, HenselRoot.power(7, 1, Z.valueOf(4), 5, Z.valueOf(2), Z.valueOf(1)).digits(0));
  }
}
