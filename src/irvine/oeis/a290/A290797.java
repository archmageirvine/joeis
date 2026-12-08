package irvine.oeis.a290;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A290797 Coefficients in 7-adic expansion of sqrt(-3).
 * @author Gregory Morse
 */
public class A290797 extends LambdaSequence {

  /** Construct the sequence. */
  public A290797() {
    super(0, HenselRoot.power(7, 1, Z.valueOf(5), 2, Z.valueOf(-3), Z.valueOf(1)).digits(0));
  }
}
