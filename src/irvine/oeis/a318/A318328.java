package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318328 The 10-adic integer a_1 = ...67812500001 satisfying a_1^5 + 1 = a_2, a_2^5 + 1 = a_3, ... , a_9^5 + 1 = a_0 and a_0^5 + 1 = a_1.
 * a_0 and a_0^5 + 1 = a_1.
 * @author Gregory Morse
 */
public class A318328 extends LambdaSequence {

  /** Construct the sequence. */
  public A318328() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(1), 5, 10).digits(0));
  }
}
