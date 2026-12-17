package irvine.oeis.a153;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A153254 Three-digit numbers with sequential digits that can be displayed on a 12-hour digital clock.
 * @author Georg Fischer
 */
public class A153254 extends FiniteSequence {

  /** Construct the sequence. */
  public A153254() {
    super(1, FINITE, IntStream.range(100, 1000)
      .filter(t -> t % 100 < 60 && Math.abs(t / 100 - t % 10) == 2 && t / 100 + t % 10 == 2 * (t / 10 % 10)).toArray());
  }
}
