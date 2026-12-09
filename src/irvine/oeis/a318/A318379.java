package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318379 The 10-adic integer a_0 = ...7644773889965429250 satisfying a_0^9 + 1 = a_1, a_1^9 + 1 = a_2, ... , a_8^9 + 1 = a_9 and a_9^9 + 1 = a_0.
 * + 1 = a_9 and a_9^9 + 1 = a_0.
 * @author Gregory Morse
 */
public class A318379 extends LambdaSequence {

  /** Construct the sequence. */
  public A318379() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(0), 9, 10).digits(0));
  }
}
