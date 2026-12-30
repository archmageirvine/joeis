package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A278529 a(n) = one-based position in the round in which n is removed in the Flavius sieve, 0 if n is never removed (when n is one of the terms of A000960).
 * @author Gregory Morse
 */
public class A278529 extends LambdaSequence {

  /** Construct the sequence. */
  public A278529() {
    super(1, n -> Z.valueOf(A278528.position(n)[1] - 1));
  }
}
