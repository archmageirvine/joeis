package irvine.oeis.a290;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A290374 10-adic integer x = ...7057 satisfying x^5 = x.
 * @author Gregory Morse
 */
public class A290374 extends LambdaSequence {

  /** Construct the sequence. */
  public A290374() {
    super(0, HenselRoot.polynomial(10, 3, Z.valueOf(57), 0, -1, 0, 0, 0, 1).digits(0));
  }
}
