package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318960 One of the two successive approximations up to 2^n for the 2-adic integer sqrt(-7). This is the 1 (mod 4) case.
 * case.
 * @author Gregory Morse
 */
public class A318960 extends LambdaSequence {

  /** Construct the sequence. */
  public A318960() {
    super(2, HenselRoot.power(2, 2, Z.valueOf(1), 2, Z.valueOf(-7), Z.valueOf(1)).approximants());
  }
}
