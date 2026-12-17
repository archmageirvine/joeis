package irvine.oeis.a115;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A115021 Numbers typed on a keyboard's numeric keypad: start at 1 and read alternately up and down until reaching 9.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A115021 extends FiniteSequence {

  /** Construct the sequence. */
  public A115021() {
    super(0, FINITE, IntStream.range(0, 9).map(k -> 1 + k / 3 + 3 * (k / 3 == 1 ? 2 - k % 3 : k % 3)).toArray());
  }
}
