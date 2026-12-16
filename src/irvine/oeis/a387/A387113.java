package irvine.oeis.a387;

import java.util.stream.IntStream;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A387113 Numbers whose prime indices do not have (strictly) choosable initial intervals.
 * @author Gregory Morse
 */
public class A387113 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A387113() {
    super(false, p -> IntStream.range(0, p.length).anyMatch(i -> p[i] < p.length - i));
  }
}
