package irvine.oeis.a199;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.CompositionPartExtremes.Extremum;
import irvine.oeis.CompositionPartExtremes.Relation;
import irvine.oeis.LambdaSequence;

/**
 * A199885 Number of compositions of n such that the greatest part is not divisible by the number of parts.
 * @author Gregory Morse
 */
public class A199885 extends LambdaSequence {

  /** Construct the sequence. */
  public A199885() {
    super(1, CompositionPartExtremes.lengthFilter(Extremum.MAXIMUM, Relation.MULTIPLE_OF_LENGTH, true));
  }
}
