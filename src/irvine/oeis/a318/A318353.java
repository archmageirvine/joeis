package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318353 The 10-adic integer b = ...2218217001 satisfying b^3 + 1 = c, c^3 + 1 = d, d^3 + 1 = a and a^3 + 1 = b.
 * @author Gregory Morse
 */
public class A318353 extends LambdaSequence {

  /** Construct the sequence. */
  public A318353() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(1), 3, 4).digits(0));
  }
}
