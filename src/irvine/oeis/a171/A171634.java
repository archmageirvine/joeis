package irvine.oeis.a171;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.CompositionPartExtremes.Extremum;
import irvine.oeis.CompositionPartExtremes.Relation;
import irvine.oeis.LambdaSequence;

/**
 * A171634 Number of compositions of n such that the number of parts is divisible by the greatest part.
 * @author Gregory Morse
 */
public class A171634 extends LambdaSequence {

  /** Construct the sequence. */
  public A171634() {
    super(1, CompositionPartExtremes.lengthFilter(Extremum.MAXIMUM, Relation.DIVIDES_LENGTH, false));
  }
}
