package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318138 The 10-adic integer d = ...8122152026 satisfying d^2 + 1 = e, e^2 + 1 = f, f^2 + 1 = a, a^2 + 1 = b, b^2 + 1 = c, and c^2 + 1 = d.
 * + 1 = c, and c^2 + 1 = d.
 * @author Gregory Morse
 */
public class A318138 extends LambdaSequence {

  /** Construct the sequence. */
  public A318138() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(6), 2, 6).digits(0));
  }
}
