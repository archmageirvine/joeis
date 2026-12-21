package irvine.oeis.a322;

import java.util.Arrays;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A322903 Odd numbers whose prime indices are all proper powers of the same number.
 * @author Gregory Morse
 */
public class A322903 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A322903() {
    super(true, p -> p[p.length - 1] > 1 && Arrays.stream(p).map(A322901::base).distinct().count() == 1);
  }
}
