package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318409 The 10-adic integer a_8 = ...6396884918212891138 satisfying a_8^9 + 1 = a_9, a_9^9 + 1 = a_0, ... , a_6^9 + 1 = a_7 and a_7^9 + 1 = a_8.
 * + 1 = a_7 and a_7^9 + 1 = a_8.
 * @author Gregory Morse
 */
public class A318409 extends LambdaSequence {

  /** Construct the sequence. */
  public A318409() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(8), 9, 10).digits(0));
  }
}
