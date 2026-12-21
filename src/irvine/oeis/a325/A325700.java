package irvine.oeis.a325;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A325700 Numbers with as many distinct even as distinct odd prime indices.
 * @author Gregory Morse
 */
public class A325700 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A325700() {
    super(true, p -> Arrays.stream(p).distinct().map(k -> (k & 1) == 0 ? 1 : -1).sum() == 0);
  }
}
