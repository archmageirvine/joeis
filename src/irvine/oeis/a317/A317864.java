package irvine.oeis.a317;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A317864 The 10-adic integer y = ...480203107738498 satisfying y^7 + 1 = x and x^7 + 1 = y.
 * @author Gregory Morse
 */
public class A317864 extends LambdaSequence {

  /** Construct the sequence. */
  public A317864() {
    super(0, HenselRoot.periodic(10, 1, Z.valueOf(8), 7, 2).digits(0));
  }
}
