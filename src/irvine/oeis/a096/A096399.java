package irvine.oeis.a096;

import irvine.math.predicate.Predicates;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.AdjacentFilterSequence;

/**
 * A096399 Numbers k such that both k and k+1 are abundant.
 * @author Gregory Morse
 */
public class A096399 extends AdjacentFilterSequence {

  /** Construct the sequence. */
  public A096399() {
    super(1, new A000027(), n -> Predicates.ABUNDANT.is(n));
  }
}
