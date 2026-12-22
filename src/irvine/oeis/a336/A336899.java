package irvine.oeis.a336;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336899 a(n) = denominator(n / (4^n - 2^n)) for n &gt; 0 and a(0) = 1.
 * @author Gregory Morse
 */
public class A336899 extends LambdaSequence {

  /** Construct the sequence. */
  public A336899() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : new Q(n, Z.FOUR.pow(n).subtract(Z.ONE.shiftLeft(n))).den());
  }
}
