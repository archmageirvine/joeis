package irvine.oeis.a290;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A290799 Coefficients in 7-adic expansion of sqrt(-5).
 * @author Gregory Morse
 */
public class A290799 extends LambdaSequence {

  /** Construct the sequence. */
  public A290799() {
    super(0, HenselRoot.power(7, 1, Z.valueOf(4), 2, Z.valueOf(-5), Z.valueOf(1)).digits(0));
  }
}
