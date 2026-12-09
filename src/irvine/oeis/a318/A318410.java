package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318410 The 10-adic integer a_9 = ...5099734869332853249 satisfying a_9^9 + 1 = a_0, a_0^9 + 1 = a_1, ... , a_7^9 + 1 = a_8 and a_8^9 + 1 = a_9.
 * + 1 = a_8 and a_8^9 + 1 = a_9.
 * @author Gregory Morse
 */
public class A318410 extends LambdaSequence {

  /** Construct the sequence. */
  public A318410() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(9), 9, 10).digits(0));
  }
}
