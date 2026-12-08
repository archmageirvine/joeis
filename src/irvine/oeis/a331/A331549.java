package irvine.oeis.a331;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331549 15-adic integer x = ...8978C2E9CE8570624D4BDA86 satisfying x^2 = x.
 * @author Gregory Morse
 */
public class A331549 extends LambdaSequence {

  /** Construct the sequence. */
  public A331549() {
    super(0, HenselRoot.polynomial(15, 1, Z.valueOf(6), 0, -1, 1).digits(0));
  }
}
