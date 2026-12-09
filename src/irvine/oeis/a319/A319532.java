package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319532 The 10-adic integer y = ...2759070000002 satisfying y^7 + 1 = z, z^7 + 1 = w, w^7 + 1 = x, and x^7 + 1 = y.
 * y.
 * @author Gregory Morse
 */
public class A319532 extends LambdaSequence {

  /** Construct the sequence. */
  public A319532() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(2), 7, 4).digits(0));
  }
}
