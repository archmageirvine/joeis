package irvine.oeis.a329;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A329048 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A329038(i) = A329038(j) for all i, j.
 * @author Gregory Morse
 */
public class A329048 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A329048() {
    super(0, new A329038());
  }
}
