package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a325.A325567;

/**
 * A379120 a(1) = 1; and for n &gt; 1, a(n) is the smallest divisor d &gt; 1 of n such that A048720(A065621(n/d),d) is equal to n.
 * @author Gregory Morse
 */
public class A379120 extends LambdaSequence {

  private static Z quotient(final Z n) {
    return n.divide(A325567.largestProper(n));
  }

  /** Construct the sequence. */
  public A379120() {
    super(1, n -> quotient(Z.valueOf(n)));
  }
}
