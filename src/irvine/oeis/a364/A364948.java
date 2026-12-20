package irvine.oeis.a364;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a001.A001597;

/**
 * A364948 Perfect powers that are equal to the sum of the first k perfect powers &gt; 1 for some k.
 * @author Georg Fischer
 */
public class A364948 extends FilterSequence {

  /** Construct the sequence. */
  public A364948() {
    super(1, new PartialSumSequence(1, new A001597().skip(1)), Predicates.POWER::is);
  }
}
