package irvine.oeis.a199;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.CompositionPartExtremes.Extremum;
import irvine.oeis.CompositionPartExtremes.Relation;
import irvine.oeis.LambdaSequence;

/**
 * A199891 Number of compositions of n such that the number of parts and the largest part and the smallest part are pairwise not coprime.
 * @author Gregory Morse
 */
public class A199891 extends LambdaSequence {

  /** Construct the sequence. */
  public A199891() {
    super(1, CompositionPartExtremes.lengthFilter(Extremum.BOTH, Relation.NOT_COPRIME, false));
  }
}
