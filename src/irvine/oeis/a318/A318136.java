package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318136 The 10-adic integer b = ...9989107802 satisfying b^2 + 1 = c, c^2 + 1 = d, d^2 + 1 = e, e^2 + 1 = f, f^2 + 1 = a, and a^2 + 1 = b.
 * + 1 = a, and a^2 + 1 = b.
 * @author Gregory Morse
 */
public class A318136 extends LambdaSequence {

  /** Construct the sequence. */
  public A318136() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(2), 2, 6).digits(0));
  }
}
