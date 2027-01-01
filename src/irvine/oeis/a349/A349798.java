package irvine.oeis.a349;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a348.A348610;

/**
 * A349798 Number of weakly alternating ordered prime factorizations of n with at least two adjacent equal parts.
 * @author Gregory Morse
 */
public class A349798 extends LambdaSequence {

  /** Construct the sequence. */
  public A349798() {
    super(1, n -> A348610.alternating(n, true, true).subtract(A348610.alternating(n, false, true)));
  }
}
