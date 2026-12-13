package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a325.A325567;

/**
 * A379127 a(1) = 1; for n &gt; 1, a(n) is the largest proper divisor d of 2n-1 such that A048720(A065621(d),(2n-1)/d) is equal to 2n-1.
 * @author Gregory Morse
 */
public class A379127 extends LambdaSequence {

  /** Construct the sequence. */
  public A379127() {
    super(1, n -> A325567.largestProper(Z.valueOf(n).multiply2().subtract(1)));
  }
}
