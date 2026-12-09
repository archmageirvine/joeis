package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318139 The 10-adic integer e = ...3455904677 satisfying e^2 + 1 = f, f^2 + 1 = a, a^2 + 1 = b, b^2 + 1 = c, c^2 + 1 = d, and d^2 + 1 = e.
 * + 1 = d, and d^2 + 1 = e.
 * @author Gregory Morse
 */
public class A318139 extends LambdaSequence {

  /** Construct the sequence. */
  public A318139() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(7), 2, 6).digits(0));
  }
}
