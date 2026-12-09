package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318332 The 10-adic integer a_5 = ...85011784225 satisfying a_5^5 + 1 = a_6, a_6^5 + 1 = a_7, ... , a_3^5 + 1 = a_4 and a_4^5 + 1 = a_5.
 * a_4 and a_4^5 + 1 = a_5.
 * @author Gregory Morse
 */
public class A318332 extends LambdaSequence {

  /** Construct the sequence. */
  public A318332() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(5), 5, 10).digits(0));
  }
}
