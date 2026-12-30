package irvine.oeis.a105;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A105022 Entries in the n-th row of Pascal's triangle that have the 2's bit set in their binary expansion.
 * @author Gregory Morse
 */
public class A105022 extends LambdaSequence {

  /** Construct the sequence. */
  public A105022() {
    super(0, n -> Integers.SINGLETON.sum(0, n, k -> Binomial.binomial(n, k).testBit(1) ? Z.ONE : Z.ZERO));
  }
}
