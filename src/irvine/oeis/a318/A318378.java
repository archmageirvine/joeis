package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318378 The 10-adic integer b = ...3944369978 satisfying b^3 + 1 = a, and a^3 + 1 = b.
 * @author Gregory Morse
 */
public class A318378 extends LambdaSequence {

  /** Construct the sequence. */
  public A318378() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(8), 3, 2).digits(0));
  }
}
