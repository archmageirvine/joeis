package irvine.oeis.a342;

import java.util.stream.IntStream;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A342191 Numbers with no adjacent prime indices having quotient &lt; 1/2.
 * @author Gregory Morse
 */
public class A342191 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A342191() {
    super(true, p -> IntStream.range(1, p.length).allMatch(k -> p[k - 1] <= 2L * p[k]));
  }
}
