package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318381 The 10-adic integer a_2 = ...9345703125000000002 satisfying a_2^9 + 1 = a_3, a_3^9 + 1 = a_4, ... , a_0^9 + 1 = a_1 and a_1^9 + 1 = a_2.
 * + 1 = a_1 and a_1^9 + 1 = a_2.
 * @author Gregory Morse
 */
public class A318381 extends LambdaSequence {

  /** Construct the sequence. */
  public A318381() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(2), 9, 10).digits(0));
  }
}
