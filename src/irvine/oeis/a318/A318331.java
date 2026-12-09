package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318331 The 10-adic integer a_4 = ...25039135394 satisfying a_4^5 + 1 = a_5, a_5^5 + 1 = a_6, ... , a_2^5+ 1 = a_3 and a_3^5 + 1 = a_4.
 * a_3 and a_3^5 + 1 = a_4.
 * @author Gregory Morse
 */
public class A318331 extends LambdaSequence {

  /** Construct the sequence. */
  public A318331() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(4), 5, 10).digits(0));
  }
}
