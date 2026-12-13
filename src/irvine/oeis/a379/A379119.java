package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A379119 a(1) = 1; for n &gt; 1, a(n) is the smallest unitary divisor d &gt; 1 of n such that A048720(A065621(sigma(n/d)),sigma(d)) is equal to sigma(n).
 * @author Gregory Morse
 */
public class A379119 extends LambdaSequence {

  /** Construct the sequence. */
  public A379119() {
    super(1, n -> Z.valueOf(n).divide(A379113.largest(n)));
  }
}
