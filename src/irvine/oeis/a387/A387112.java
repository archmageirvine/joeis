package irvine.oeis.a387;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A387112 Numbers with (strictly) choosable initial intervals of prime indices.
 * @author Gregory Morse
 */
public class A387112 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A387112() {
    super(true, p -> !PrimeIndexChoices.intervals(p).isZero());
  }
}
