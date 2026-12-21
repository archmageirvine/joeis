package irvine.oeis.a322;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A322902 Numbers whose prime indices are all proper powers of the same number.
 * @author Gregory Morse
 */
public class A322902 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A322902() {
    super(true, p -> Arrays.stream(p).map(A322901::base).distinct().count() == 1);
  }
}
