package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318380 The 10-adic integer a_1 = ...7705078125000000001 satisfying a_1^9 + 1 = a_2, a_2^9 + 1 = a_3, ... , a_9^9 + 1 = a_0 and a_0^9 + 1 = a_1.
 * + 1 = a_0 and a_0^9 + 1 = a_1.
 * @author Gregory Morse
 */
public class A318380 extends LambdaSequence {

  /** Construct the sequence. */
  public A318380() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(1), 9, 10).digits(0));
  }
}
