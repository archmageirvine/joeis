package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318135 The 10-adic integer a = ...1588948901 satisfying a^2 + 1 = b, b^2 + 1 = c, c^2 + 1 = d, d^2 + 1 = e, e^2 + 1 = f, and f^2 + 1 = a.
 * + 1 = f, and f^2 + 1 = a.
 * @author Gregory Morse
 */
public class A318135 extends LambdaSequence {

  /** Construct the sequence. */
  public A318135() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(1), 2, 6).digits(0));
  }
}
