package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.BelgianNumbers;

/**
 * A257778 Smallest k, such that n is a Belgian-k number.
 * @author Gregory Morse
 */
public class A257778 extends LambdaSequence {

  /** Construct the sequence. */
  public A257778() {
    super(0, n -> Z.valueOf(Integer.numberOfTrailingZeros(BelgianNumbers.starts(n))));
  }
}
