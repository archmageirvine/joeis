package irvine.oeis.a368;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A368275 Fibonacci zig-zag function.
 * @author Gregory Morse
 */
public class A368275 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A368275() {
    super(0, new long[] {1, 1, 2}, (n, a) -> a.apply(n / 2).add(a.apply(n / 2 + ((n & 1) == 0 ? 1 : -1)))
            .add(1));
  }
}
