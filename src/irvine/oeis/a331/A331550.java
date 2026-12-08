package irvine.oeis.a331;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331550 15-adic integer x = ...65762C0520697E8CA1A31469 satisfying x^3 = x.
 * @author Gregory Morse
 */
public class A331550 extends LambdaSequence {

  /** Construct the sequence. */
  public A331550() {
    super(0, HenselRoot.polynomial(15, 1, Z.valueOf(9), 0, -1, 0, 1).digits(0));
  }
}
