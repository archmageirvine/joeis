package irvine.oeis.a328;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A328764 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A328763(i) = A328763(j) for all i, j.
 * @author Gregory Morse
 */
public class A328764 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328764() {
    super(0, new A328763());
  }
}
