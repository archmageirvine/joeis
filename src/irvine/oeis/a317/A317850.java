package irvine.oeis.a317;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A317850 The 10-adic integer x = ...603097394847873 satisfying x^7 + 1 = y and y^7 + 1 = x.
 * @author Gregory Morse
 */
public class A317850 extends LambdaSequence {

  /** Construct the sequence. */
  public A317850() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(3), 7, 2).digits(0));
  }
}
