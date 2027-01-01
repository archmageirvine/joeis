package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A092525 To binary representation of n, append as many ones as there are trailing zeros.
 * @author Gregory Morse
 */
public class A092525 extends LambdaSequence {

  /** Construct the sequence. */
  public A092525() {
    super(1, n -> Z.valueOf(n + 1).shiftLeft(Long.numberOfTrailingZeros(n)).subtract(1));
  }
}
