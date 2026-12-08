package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225450 10-adic integer x such that x^7 == (2*(10^n-1)/9)+1 mod 10^n for all n.
 * @author Gregory Morse
 */
public class A225450 extends LambdaSequence {

  /** Construct the sequence. */
  public A225450() {
    super(1, HenselRoot.power(10, 1, Z.valueOf(7), 7, Z.valueOf(7), Z.valueOf(9)).digits(1));
  }
}
