package irvine.oeis.a367;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A367683 Numbers whose sorted prime signature is the same as the multiset multiplicity kernel of their prime indices.
 * @author Gregory Morse
 */
public class A367683 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A367683() {
    super(true, p -> Arrays.equals(Arrays.stream(runs(p)).sorted().toArray(), A367579.kernel(p, false)));
  }
}
