package irvine.oeis.a329;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A329353 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A329352(i) = A329352(j) for all i, j.
 * @author Gregory Morse
 */
public class A329353 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A329353() {
    super(1, new A329352());
  }
}
