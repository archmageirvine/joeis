package irvine.oeis.a124;

import java.util.stream.IntStream;

import irvine.oeis.a002.A002252;

/**
 * A124517 Order of letters on an American keyboard reading top to bottom, left to right.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A124517 extends A002252 {

  private static int[] columns() {
    final IntStream.Builder keys = IntStream.builder();
    for (int k = 0; k < TOP.length(); ++k) {
      keys.add(TOP.charAt(k));
      if (k < HOME.length()) {
        keys.add(HOME.charAt(k));
      }
      if (k < BOTTOM.length()) {
        keys.add(BOTTOM.charAt(k));
      }
    }
    return keys.build().map(c -> c - 'A' + 1).toArray();
  }

  /** Construct the sequence. */
  public A124517() {
    super(columns());
  }
}
