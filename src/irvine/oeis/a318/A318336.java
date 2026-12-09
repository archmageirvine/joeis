package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318336 The 10-adic integer a_9 = ...75576244769 satisfying a_9^5 + 1 = a_0, a_0^5 + 1 = a_1, ... , a_7^5 + 1 = a_8 and a_8^5 + 1 = a_9.
 * a_8 and a_8^5 + 1 = a_9.
 * @author Gregory Morse
 */
public class A318336 extends LambdaSequence {

  /** Construct the sequence. */
  public A318336() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(9), 5, 10).digits(0));
  }
}
