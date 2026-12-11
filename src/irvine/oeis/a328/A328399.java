package irvine.oeis.a328;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A328399 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A328475(i) = A328475(j) for all i, j.
 * @author Gregory Morse
 */
public class A328399 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328399() {
    super(0, new A328475());
  }
}
