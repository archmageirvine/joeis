package irvine.oeis.a290;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A290373 10-adic integer x = ...2943 satisfying x^5 = x.
 * @author Gregory Morse
 */
public class A290373 extends LambdaSequence {

  /** Construct the sequence. */
  public A290373() {
    super(0, HenselRoot.polynomial(10, 3, Z.valueOf(943), 0, -1, 0, 0, 0, 1).digits(0));
  }
}
