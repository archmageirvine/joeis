package irvine.oeis.a317;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A317698 The 10-adic integer a = ...580984952634 satisfying a^3 + 1 = b, b^3 + 1 = c, c^3 + 1 = d, and d^3 + 1 = a.
 * a.
 * @author Gregory Morse
 */
public class A317698 extends LambdaSequence {

  /** Construct the sequence. */
  public A317698() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(4), 3, 4).digits(0));
  }
}
