package irvine.oeis.a355;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a354.A354165;

/**
 * A355012 Prime powers (p^k, k &gt;= 2) in A090252 in order of appearance.
 * @author Gregory Morse
 */
public class A355012 extends FilterSequence {

  /** Construct the sequence. */
  public A355012() {
    super(1, new A354165(), Predicates.NONTRIVIAL_PRIME_POWER::is);
  }
}
