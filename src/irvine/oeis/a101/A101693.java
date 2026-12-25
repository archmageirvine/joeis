package irvine.oeis.a101;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A101693 A modular binomial sum transform of 2^n.
 * @author Gregory Morse
 */
public class A101693 extends LambdaSequence {

  /** Construct the sequence. */
  public A101693() {
    super(0, n -> Integers.SINGLETON.sum(0, n, d -> Binomial.binomial((2 * n) - 2, d).mod(Z.TWO).multiply(Z.TWO.pow(d))));
  }
}
