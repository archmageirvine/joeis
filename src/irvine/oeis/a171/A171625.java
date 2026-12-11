package irvine.oeis.a171;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.CompositionPartExtremes.Extremum;
import irvine.oeis.CompositionPartExtremes.Relation;
import irvine.oeis.LambdaSequence;

/**
 * A171625 Number of compositions of n such that the number of parts is divisible by the smallest part.
 * @author Gregory Morse
 */
public class A171625 extends LambdaSequence {

  /** Construct the sequence. */
  public A171625() {
    super(1, CompositionPartExtremes.lengthFilter(Extremum.MINIMUM, Relation.DIVIDES_LENGTH, false));
  }
}
