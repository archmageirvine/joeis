package irvine.oeis.a379;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A379316 Positive integers whose prime indices include a unique squarefree number.
 * @author Gregory Morse
 */
public class A379316 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A379316() {
    super(false, p -> Arrays.stream(p).filter(v -> squareFree(v)).count() == 1);
  }
}
