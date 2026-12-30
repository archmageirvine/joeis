package irvine.oeis.a328;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A328401 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A328400(i) = A328400(j) for all i, j.
 * @author Gregory Morse
 */
public class A328401 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328401() {
    super(1, new A328400());
  }
}
