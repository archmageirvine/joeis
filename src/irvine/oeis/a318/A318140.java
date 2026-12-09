package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318140 The 10-adic integer f = ...6510474330 satisfying f^2 + 1 = a, a^2 + 1 = b, b^2 + 1 = c, c^2 + 1 = d, d^2 + 1 = e, and e^2 + 1 = f.
 * + 1 = e, and e^2 + 1 = f.
 * @author Gregory Morse
 */
public class A318140 extends LambdaSequence {

  /** Construct the sequence. */
  public A318140() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(0), 2, 6).digits(0));
  }
}
