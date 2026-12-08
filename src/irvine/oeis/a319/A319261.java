package irvine.oeis.a319;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319261 The 10-adic integer x = ...09600385 satisfying x^7 + 1 = y, y^7 + 1 = z, z^7 + 1 = w, and w^7 + 1 = x.
 * @author Gregory Morse
 */
public class A319261 extends LambdaSequence {

  /** Construct the sequence. */
  public A319261() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(5), 7, 4).digits(0));
  }
}
