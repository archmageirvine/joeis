package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318327 The 10-adic integer a_0 = ...34474674850 satisfying a_0^5 + 1 = a_1, a_1^5 + 1 = a_2, ..., a_8^5 + 1 = a_9 and a_9^5 + 1 = a_0.
 * a_9 and a_9^5 + 1 = a_0.
 * @author Gregory Morse
 */
public class A318327 extends LambdaSequence {

  /** Construct the sequence. */
  public A318327() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(0), 5, 10).digits(0));
  }
}
