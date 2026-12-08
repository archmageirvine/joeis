package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318377 The 10-adic integer a = ...1825229353 satisfying a^3 + 1 = b, and b^3 + 1 = a.
 * @author Gregory Morse
 */
public class A318377 extends LambdaSequence {

  /** Construct the sequence. */
  public A318377() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(3), 3, 2).digits(0));
  }
}
