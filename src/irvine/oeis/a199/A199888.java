package irvine.oeis.a199;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.CompositionPartExtremes.Extremum;
import irvine.oeis.CompositionPartExtremes.Relation;
import irvine.oeis.LambdaSequence;

/**
 * A199888 Number of compositions of n such that the number of parts and the smallest part are coprime.
 * @author Gregory Morse
 */
public class A199888 extends LambdaSequence {

  /** Construct the sequence. */
  public A199888() {
    super(1, CompositionPartExtremes.lengthFilter(Extremum.MINIMUM, Relation.COPRIME, false));
  }
}
