package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318300 The 10-adic integer c = ...74337357626 satisfying c^3 + 1 = d, d^3 + 1 = a, a^3 + 1 = b, and b^3 + 1 = c.
 * @author Gregory Morse
 */
public class A318300 extends LambdaSequence {

  /** Construct the sequence. */
  public A318300() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(6), 3, 4).digits(0));
  }
}
