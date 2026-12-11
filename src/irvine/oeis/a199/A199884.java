package irvine.oeis.a199;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.CompositionPartExtremes.Extremum;
import irvine.oeis.CompositionPartExtremes.Relation;
import irvine.oeis.LambdaSequence;

/**
 * A199884 Number of compositions of n such that the number of parts is not divisible by the greatest part.
 * @author Gregory Morse
 */
public class A199884 extends LambdaSequence {

  /** Construct the sequence. */
  public A199884() {
    super(1, CompositionPartExtremes.lengthFilter(Extremum.MAXIMUM, Relation.DIVIDES_LENGTH, true));
  }
}
