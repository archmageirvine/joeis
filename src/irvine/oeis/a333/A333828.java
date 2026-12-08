package irvine.oeis.a333;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333828 The 20-adic integer x = ...70D9AE7F1DI8 satisfying x^5 = x.
 * @author Gregory Morse
 */
public class A333828 extends LambdaSequence {

  /** Construct the sequence. */
  public A333828() {
    super(0, HenselRoot.polynomial(20, 1, Z.valueOf(8), 0, -1, 0, 0, 0, 1).digits(0));
  }
}
