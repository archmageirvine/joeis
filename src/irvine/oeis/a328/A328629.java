package irvine.oeis.a328;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328629 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A046523(A328627(i)) = A046523(A328627(j)) for all i, j.
 * @author Gregory Morse
 */
public class A328629 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328629() {
    super(0, new SimpleTransformSequence(0, new A328626(), n -> A328628.signature(n, false)));
  }
}
