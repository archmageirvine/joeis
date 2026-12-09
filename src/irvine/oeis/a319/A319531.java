package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319531 The 10-adic integer x = ...7537010000001 satisfying x^7 + 1 = y, y^7 + 1 = z, z^7 + 1 = w, and w^7 + 1 = x.
 * x.
 * @author Gregory Morse
 */
public class A319531 extends LambdaSequence {

  /** Construct the sequence. */
  public A319531() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(1), 7, 4).digits(0));
  }
}
