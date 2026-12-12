package irvine.oeis.a171;

import irvine.oeis.CompositionPartExtremes;
import irvine.oeis.CompositionPartExtremes.Extremum;
import irvine.oeis.CompositionPartExtremes.Relation;
import irvine.oeis.LambdaSequence;

/**
 * A171628 Number of compositions of n such that the smallest part is divisible by the number of parts.
 * @author Gregory Morse
 */
public class A171628 extends LambdaSequence {

  /** Construct the sequence. */
  public A171628() {
    super(1, CompositionPartExtremes.lengthFilter(Extremum.MINIMUM, Relation.MULTIPLE_OF_LENGTH, false));
  }
}
