package irvine.oeis.a328;

import java.util.Arrays;

import irvine.math.partition.PartitionConnectivity;
import irvine.math.predicate.Predicates;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A328514 MM-numbers of connected sets of sets.
 * @author Gregory Morse
 */
public class A328514 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A328514() {
    super(true, p -> distinct(p) && PartitionConnectivity.connected(p)
      && Arrays.stream(p).allMatch(k -> Predicates.SQUARE_FREE.is(k)));
  }
}
