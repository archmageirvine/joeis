package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318384 The 10-adic integer a_5 = ...3747888971752538625 satisfying a_5^9 + 1 = a_6, a_6^9 + 1 = a_7, ... , a_3^9 + 1 = a_4 and a_4^9 + 1 = a_5.
 * + 1 = a_4 and a_4^9 + 1 = a_5.
 * @author Gregory Morse
 */
public class A318384 extends LambdaSequence {

  /** Construct the sequence. */
  public A318384() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(5), 9, 10).digits(0));
  }
}
