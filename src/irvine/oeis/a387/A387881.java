package irvine.oeis.a387;

import java.util.stream.IntStream;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A387881 Numbers whose prime indices are subdiagonal.
 * @author Gregory Morse
 */
public class A387881 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A387881() {
    super(true, p -> IntStream.range(0, p.length).allMatch(i -> p[i] <= p.length - i));
  }
}
