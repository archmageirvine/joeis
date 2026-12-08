package irvine.oeis.a290;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A290798 Coefficients in 7-adic expansion of sqrt(-5).
 * @author Gregory Morse
 */
public class A290798 extends LambdaSequence {

  /** Construct the sequence. */
  public A290798() {
    super(0, HenselRoot.power(7, 1, Z.valueOf(3), 2, Z.valueOf(-5), Z.valueOf(1)).digits(0));
  }
}
