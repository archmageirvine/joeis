package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318334 The 10-adic integer a_7 = ...89599609377 satisfying a_7^5 + 1 = a_8, a_8^5 + 1 = a_9, ... , a_5^5 + 1 = a_6 and a_6^5 + 1 = a_7.
 * a_6 and a_6^5 + 1 = a_7.
 * @author Gregory Morse
 */
public class A318334 extends LambdaSequence {

  /** Construct the sequence. */
  public A318334() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(7), 5, 10).digits(0));
  }
}
