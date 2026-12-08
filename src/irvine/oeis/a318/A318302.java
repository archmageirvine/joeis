package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318302 The 10-adic integer d = ...24802510377 satisfying d^3 + 1 = a, a^3 + 1 = b, b^3 + 1 = c, and c^3 + 1 = d.
 * @author Gregory Morse
 */
public class A318302 extends LambdaSequence {

  /** Construct the sequence. */
  public A318302() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(7), 3, 4).digits(0));
  }
}
