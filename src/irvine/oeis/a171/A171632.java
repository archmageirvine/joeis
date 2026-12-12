package irvine.oeis.a171;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.CompositionPartExtremes.Extremum;
import irvine.oeis.CompositionPartExtremes.Relation;
import irvine.oeis.LambdaSequence;

/**
 * A171632 Number of compositions of n such that the greatest part is divisible by the number of parts.
 * @author Gregory Morse
 */
public class A171632 extends LambdaSequence {

  /** Construct the sequence. */
  public A171632() {
    super(1, CompositionPartExtremes.lengthFilter(Extremum.MAXIMUM, Relation.MULTIPLE_OF_LENGTH, false));
  }
}
