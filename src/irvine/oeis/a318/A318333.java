package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318333 The 10-adic integer a_6 = ...17275390626 satisfying a_6^5 + 1 = a_7, a_7^5 + 1 = a_8, ... , a_4^5 + 1 = a_5 and a_5^5 + 1 = a_6.
 * a_5 and a_5^5 + 1 = a_6.
 * @author Gregory Morse
 */
public class A318333 extends LambdaSequence {

  /** Construct the sequence. */
  public A318333() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(6), 5, 10).digits(0));
  }
}
