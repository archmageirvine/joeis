package irvine.oeis.a290;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A290372 10-adic integer x = ...5807 satisfying x^5 = x.
 * @author Gregory Morse
 */
public class A290372 extends LambdaSequence {

  /** Construct the sequence. */
  public A290372() {
    super(0, HenselRoot.polynomial(10, 3, Z.valueOf(807), 0, -1, 0, 0, 0, 1).digits(0));
  }
}
