package irvine.oeis.a079;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A079001 Digital equivalents of letters A, B, C, ..., Z on touch-tone telephone keypad.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A079001 extends FiniteSequence {

  /** Construct the sequence. */
  public A079001() {
    // Keys 7 and 9 accommodate four letters each.
    super(1, FINITE, IntStream.rangeClosed('A', 'Z').map(c -> Math.min(9, 2 + (c - 'A' - (c >= 'S' ? 1 : 0)) / 3)).toArray());
  }
}
