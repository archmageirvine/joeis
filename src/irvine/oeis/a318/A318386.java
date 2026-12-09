package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318386 The 10-adic integer a_7 = ...5448818206787109377 satisfying a_7^9 + 1 = a_8, a_8^9 + 1 = a_9, ... , a_5^9 + 1 = a_6 and a_6^9 + 1 = a_7.
 * + 1 = a_6 and a_6^9 + 1 = a_7.
 * @author Gregory Morse
 */
public class A318386 extends LambdaSequence {

  /** Construct the sequence. */
  public A318386() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(7), 9, 10).digits(0));
  }
}
