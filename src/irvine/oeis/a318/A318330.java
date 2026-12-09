package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318330 The 10-adic integer a_3 = ...25000000033 satisfying a_3^5 + 1 = a_4, a_4^5 + 1 = a_5, ... , a_1^5+ 1 = a_2 and a_2^5 + 1 = a_3.
 * a_2 and a_2^5 + 1 = a_3.
 * @author Gregory Morse
 */
public class A318330 extends LambdaSequence {

  /** Construct the sequence. */
  public A318330() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(3), 5, 10).digits(0));
  }
}
