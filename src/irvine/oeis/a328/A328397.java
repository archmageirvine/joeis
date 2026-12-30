package irvine.oeis.a328;

import irvine.oeis.a276.A276086;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328397 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A328400(A276087(i)) = A328400(A276087(j)) for all i, j.
 * @author Gregory Morse
 */
public class A328397 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328397() {
    super(0, new SimpleTransformSequence(0, new A276086(), n -> A328628.signature(n, true)));
  }
}
