package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318383 The 10-adic integer a_4 = ...8996619787545743874 satisfying a_4^9 + 1 = a_5, a_5^9 + 1 = a_6, ... , a_2^9 + 1 = a_3 and a_3^9 + 1 = a_4.
 * + 1 = a_3 and a_3^9 + 1 = a_4.
 * @author Gregory Morse
 */
public class A318383 extends LambdaSequence {

  /** Construct the sequence. */
  public A318383() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(4), 9, 10).digits(0));
  }
}
