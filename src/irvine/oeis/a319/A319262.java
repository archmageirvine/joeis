package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319262 The 10-adic integer y = ...22890626 satisfying y^7 + 1 = z, z^7 + 1 = w, w^7 + 1 = x, and x^7 + 1 = y.
 * @author Gregory Morse
 */
public class A319262 extends LambdaSequence {

  /** Construct the sequence. */
  public A319262() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(6), 7, 4).digits(0));
  }
}
