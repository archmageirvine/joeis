package irvine.oeis.a142;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A142721 An even-odd sequence: a(n) = n/2 if n is even, or a(n-1) + 2^floor(log_2(n+1)) otherwise.
 * @author Gregory Morse
 */
public class A142721 extends LambdaSequence {

  /** Construct the sequence. */
  public A142721() {
    super(0, n -> Z.valueOf(n / 2 + ((n & 1) == 0 ? 0 : Long.highestOneBit(n + 1))));
  }
}
