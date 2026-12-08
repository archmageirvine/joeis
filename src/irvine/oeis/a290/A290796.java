package irvine.oeis.a290;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A290796 Coefficients in 7-adic expansion of sqrt(-3).
 * @author Gregory Morse
 */
public class A290796 extends LambdaSequence {

  /** Construct the sequence. */
  public A290796() {
    super(0, HenselRoot.power(7, 1, Z.valueOf(2), 2, Z.valueOf(-3), Z.valueOf(1)).digits(0));
  }
}
