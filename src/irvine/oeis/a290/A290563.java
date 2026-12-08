package irvine.oeis.a290;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A290563 Coefficients in 5-adic expansion of 3^(1/3).
 * @author Gregory Morse
 */
public class A290563 extends LambdaSequence {

  /** Construct the sequence. */
  public A290563() {
    super(0, HenselRoot.power(5, 1, Z.valueOf(2), 3, Z.valueOf(3), Z.valueOf(1)).digits(0));
  }
}
