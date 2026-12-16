package irvine.oeis.a379;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A379307 Positive integers whose prime indices include no squarefree numbers.
 * @author Gregory Morse
 */
public class A379307 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A379307() {
    super(true, p -> Arrays.stream(p).noneMatch(v -> squareFree(v)));
  }
}
