package irvine.oeis.a206;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A206916 Index of the least binary palindrome &gt;=n; also the "upper inverse" of A006995.
 * @author Gregory Morse
 */
public class A206916 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A206916() {
    super(0, new A206915(), (n, t) -> Predicates.PALINDROME.is(2, n) ? t : t.add(1));
  }
}
