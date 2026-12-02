package irvine.oeis.a329;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A329351 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A329350(i) = A329350(j) for all i, j.
 * @author Gregory Morse
 */
public class A329351 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A329351() {
    super(1, new A329350());
  }
}
