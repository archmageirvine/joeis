package irvine.oeis.a363;

import java.util.stream.IntStream;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363621 Positive integers whose prime indices have reverse-weighted alternating sum 0.
 * @author Gregory Morse
 */
public class A363621 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363621() {
    super(true, p -> IntStream.range(0, p.length).mapToLong(i -> ((i & 1) == 0 ? 1 : -1) * (i + 1L) * p[i]).sum() == 0);
  }
}
