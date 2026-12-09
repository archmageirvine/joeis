package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319530 The 10-adic integer w = ...6485222491010 satisfying w^7 + 1 = x, x^7 + 1 = y, y^7 + 1 = z, and z^7 + 1 = w.
 * w.
 * @author Gregory Morse
 */
public class A319530 extends LambdaSequence {

  /** Construct the sequence. */
  public A319530() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(0), 7, 4).digits(0));
  }
}
