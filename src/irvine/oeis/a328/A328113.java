package irvine.oeis.a328;

import irvine.oeis.a327.A327963;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A328113 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A327963(i) = A327963(j) for all i, j.
 * @author Gregory Morse
 */
public class A328113 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328113() {
    super(1, new A327963());
  }
}
