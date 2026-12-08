package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318352 The 10-adic integer a = ...4680316730 satisfying a^3 + 1 = b, b^3 + 1 = c, c^3 + 1 = d and d^3 + 1 = a.
 * @author Gregory Morse
 */
public class A318352 extends LambdaSequence {

  /** Construct the sequence. */
  public A318352() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(0), 3, 4).digits(0));
  }
}
