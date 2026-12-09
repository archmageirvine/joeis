package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318329 The 10-adic integer a_2 = ...39062500002 satisfying a_2^5 + 1 = a_3, a_3^5 + 1 = a_4, ... , a_0^5+ 1 = a_1 and a_1^5 + 1 = a_2.
 * a_1 and a_1^5 + 1 = a_2.
 * @author Gregory Morse
 */
public class A318329 extends LambdaSequence {

  /** Construct the sequence. */
  public A318329() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(2), 5, 10).digits(0));
  }
}
