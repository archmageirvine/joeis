package irvine.oeis.a128;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a014.A014137;

/**
 * A128287 Nonprime numbers k such that k divides A014137(k).
 * @author Georg Fischer
 */
public class A128287 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A128287() {
    super(1, 1, new A014137().skip(1), (k, v) -> !Predicates.PRIME.is(k) && v.mod(k) == 0);
  }
}
