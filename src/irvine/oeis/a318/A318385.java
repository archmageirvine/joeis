package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318385 The 10-adic integer a_6 = ...1601963043212890626 satisfying a_6^9 + 1 = a_7, a_7^9 + 1 = a_8, ... , a_4^9 + 1 = a_5 and a_5^9 + 1 = a_6.
 * + 1 = a_5 and a_5^9 + 1 = a_6.
 * @author Gregory Morse
 */
public class A318385 extends LambdaSequence {

  /** Construct the sequence. */
  public A318385() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(6), 9, 10).digits(0));
  }
}
