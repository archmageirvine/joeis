package irvine.oeis.a366;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A366748 Numbers k such that (sum of odd prime indices of k) = (sum of even prime indices of k).
 * @author Gregory Morse
 */
public class A366748 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A366748() {
    super(true, p -> Arrays.stream(p).mapToLong(k -> (k & 1) == 0 ? k : -k).sum() == 0);
  }
}
