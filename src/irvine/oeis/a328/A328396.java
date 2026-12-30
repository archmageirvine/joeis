package irvine.oeis.a328;

import irvine.oeis.a327.A327860;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328396 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n) = A046523(A276086(A003415(A276086(n)))).
 * @author Gregory Morse
 */
public class A328396 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328396() {
    super(0, new SimpleTransformSequence(0, new A327860(), n -> A328628.signature(n, false)));
  }
}
