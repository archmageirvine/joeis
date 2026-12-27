package irvine.oeis.a322;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A322311 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; A322310(i) = A322310(j) for all i, j.
 * @author Gregory Morse
 */
public class A322311 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A322311() {
    super(1, new A322310());
  }
}
