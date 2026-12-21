package irvine.oeis.a333;

import java.util.stream.IntStream;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A333195 Numbers with three consecutive prime indices in arithmetic progression.
 * @author Gregory Morse
 */
public class A333195 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A333195() {
    super(false, p -> IntStream.range(2, p.length).anyMatch(k -> (long) p[k] + p[k - 2] == 2L * p[k - 1]));
  }
}
