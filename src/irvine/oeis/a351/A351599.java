package irvine.oeis.a351;

import irvine.oeis.LeastLambdaSequence;

/**
 * A351599 a(n) is the smallest integer m &gt; 0 such that m*n is a digitally balanced number (A031443).
 * @author Gregory Morse
 */
public class A351599 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A351599() {
    super(1, (n, k) -> {
      final long m = (long) n * k;
      return 2 * Long.bitCount(m) == Long.SIZE - Long.numberOfLeadingZeros(m);
    }, 1, ONE);
  }
}
