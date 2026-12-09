package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318382 The 10-adic integer a_3 = ...2500000000000000513 satisfying a_3^9 + 1 = a_4, a_4^9 + 1 = a_5, ... , a_1^9 + 1 = a_2 and a_2^9 + 1 = a_3.
 * + 1 = a_2 and a_2^9 + 1 = a_3.
 * @author Gregory Morse
 */
public class A318382 extends LambdaSequence {

  /** Construct the sequence. */
  public A318382() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(3), 9, 10).digits(0));
  }
}
