package irvine.oeis.a249;

import java.util.stream.IntStream;

import irvine.oeis.a002.A002252;

/**
 * A249913 Numbers in accordance with alphabet placement on a qwerty keyboard.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A249913 extends A002252 {

  private static int digit(final int c) {
    final int k = TOP.indexOf(c);
    if (k >= 0) {
      // The top letter row is staggered half a key to the right of the number row.
      return (k + 1) % 10 + (k == 9 ? 0 : (k + 2) % 10);
    }
    return (Math.max(HOME.indexOf(c), BOTTOM.indexOf(c)) + 2) % 10;
  }

  /** Construct the sequence. */
  public A249913() {
    super(IntStream.rangeClosed('A', 'Z').map(A249913::digit).toArray());
  }
}
