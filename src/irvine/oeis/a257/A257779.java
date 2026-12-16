package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.BelgianNumbers;

/**
 * A257779 Largest k, such that n is a Belgian-k number.
 * @author Gregory Morse
 */
public class A257779 extends LambdaSequence {

  /** Construct the sequence. */
  public A257779() {
    super(0, n -> Z.valueOf(31 - Integer.numberOfLeadingZeros(BelgianNumbers.starts(n))));
  }
}
