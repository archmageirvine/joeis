package irvine.oeis.a360;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A360249 Numbers for which the prime indices have the same median as the distinct prime indices.
 * @author Gregory Morse
 */
public class A360249 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360249() {
    super(true, p -> median2(p) == median2(Arrays.stream(p).distinct().toArray()));
  }
}
