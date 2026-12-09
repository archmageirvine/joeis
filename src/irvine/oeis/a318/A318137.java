package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318137 The 10-adic integer c = ...9977271205 satisfying c^2 + 1 = d, d^2 + 1 = e, e^2 + 1 = f, f^2 + 1 = a, a^2 + 1 = b, and b^2 + 1 = c.
 * + 1 = b, and b^2 + 1 = c.
 * @author Gregory Morse
 */
public class A318137 extends LambdaSequence {

  /** Construct the sequence. */
  public A318137() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(5), 2, 6).digits(0));
  }
}
