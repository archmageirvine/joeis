package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225455 10-adic integer x such that x^9 == (10^n-1)/9 mod 10^n for all n.
 * @author Gregory Morse
 */
public class A225455 extends LambdaSequence {

  /** Construct the sequence. */
  public A225455() {
    super(1, HenselRoot.power(10, 1, Z.valueOf(1), 9, Z.valueOf(-1), Z.valueOf(9)).digits(1));
  }
}
