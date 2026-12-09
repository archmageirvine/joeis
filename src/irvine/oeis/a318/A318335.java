package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318335 The 10-adic integer a_8 = ...74462890658 satisfying a_8^5 + 1 = a_9, a_9^5 + 1 = a_0, ... , a_6^5 + 1 = a_7 and a_7^5 + 1 = a_8.
 * a_7 and a_7^5 + 1 = a_8.
 * @author Gregory Morse
 */
public class A318335 extends LambdaSequence {

  /** Construct the sequence. */
  public A318335() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(8), 5, 10).digits(0));
  }
}
