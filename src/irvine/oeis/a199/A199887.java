package irvine.oeis.a199;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.CompositionPartExtremes.Extremum;
import irvine.oeis.CompositionPartExtremes.Relation;
import irvine.oeis.LambdaSequence;

/**
 * A199887 Number of compositions of n such that the number of parts and the greatest part are not coprime.
 * @author Gregory Morse
 */
public class A199887 extends LambdaSequence {

  /** Construct the sequence. */
  public A199887() {
    super(1, CompositionPartExtremes.lengthFilter(Extremum.MAXIMUM, Relation.NOT_COPRIME, false));
  }
}
