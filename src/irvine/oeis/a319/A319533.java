package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319533 The 10-adic integer z = ...6063360000129 satisfying z^7 + 1 = w, w^7 + 1 = x, x^7 + 1 = y, and y^7 + 1 = z.
 * z.
 * @author Gregory Morse
 */
public class A319533 extends LambdaSequence {

  /** Construct the sequence. */
  public A319533() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(9), 7, 4).digits(0));
  }
}
