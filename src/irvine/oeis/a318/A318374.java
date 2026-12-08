package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318374 The 10-adic integer d = ...8865812009 satisfying d^3 + 1 = a, a^3 + 1 = b, b^3 + 1 = c and c^3 + 1 = d.
 * @author Gregory Morse
 */
public class A318374 extends LambdaSequence {

  /** Construct the sequence. */
  public A318374() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(9), 3, 4).digits(0));
  }
}
