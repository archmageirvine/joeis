package irvine.oeis.a395;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A395834 Digits of the 10-adic integer x satisfying x = 1 + 10*x^2.
 * @author Gregory Morse
 */
public class A395834 extends LambdaSequence {

  /** Construct the sequence. */
  public A395834() {
    super(0, HenselRoot.polynomial(10, 1, Z.valueOf(1), -1, 1, -10).digits(0));
  }
}
