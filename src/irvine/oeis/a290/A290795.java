package irvine.oeis.a290;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A290795 Coefficients in 7-adic expansion of sqrt(-6).
 * @author Gregory Morse
 */
public class A290795 extends LambdaSequence {

  /** Construct the sequence. */
  public A290795() {
    super(0, HenselRoot.power(7, 1, Z.valueOf(6), 2, Z.valueOf(-6), Z.valueOf(1)).digits(0));
  }
}
