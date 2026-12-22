package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A350460 Positive integers k such that if p is the next prime &gt; k then p - k is prime.
 * @author Gregory Morse
 */
public class A350460 extends FilterSequence {

  /** Construct the sequence. */
  public A350460() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.NEXT_PRIME.z(n).subtract(n).abs().isProbablePrime());
  }
}
