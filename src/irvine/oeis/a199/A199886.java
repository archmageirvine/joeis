package irvine.oeis.a199;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.CompositionPartExtremes.Extremum;
import irvine.oeis.CompositionPartExtremes.Relation;
import irvine.oeis.LambdaSequence;

/**
 * A199886 Number of compositions of n such that the number of parts and the greatest part are coprime.
 * @author Gregory Morse
 */
public class A199886 extends LambdaSequence {

  /** Construct the sequence. */
  public A199886() {
    super(1, CompositionPartExtremes.lengthFilter(Extremum.MAXIMUM, Relation.COPRIME, false));
  }
}
