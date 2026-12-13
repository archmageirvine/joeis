package irvine.oeis.a351;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A351540 Numbers k that have an odd prime factor p such that p^(1+valuation(k,p)) divides sigma(k).
 * @author Gregory Morse
 */
public class A351540 extends FilterSequence {

  /** Construct the sequence. */
  public A351540() {
    super(1, new A000027(), n -> A351539.count(n) > 0);
  }
}
