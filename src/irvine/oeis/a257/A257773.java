package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.BelgianNumbers;

/**
 * A257773 Number of numbers k, 0 &lt;= k &lt;= 9, such that n is a Belgian-k number.
 * @author Gregory Morse
 */
public class A257773 extends LambdaSequence {

  /** Construct the sequence. */
  public A257773() {
    super(0, n -> Z.valueOf(Integer.bitCount(BelgianNumbers.starts(n))));
  }
}
