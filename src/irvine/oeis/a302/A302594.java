package irvine.oeis.a302;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A302594
 * @author Gregory Morse
 */
public class A302594 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A302594() {
    super(true, p -> Arrays.stream(p).allMatch(v -> v == 1 || (v == p[0] && prime(v))));
  }
}
