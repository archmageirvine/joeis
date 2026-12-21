package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A229764 Nim sequence of MARK: the game on n counters in which the legal moves are to remove 1 counter or to halve the number of counters and round down.
 * @author Gregory Morse
 */
public class A229764 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A229764() {
    super(0, new long[] {0}, (n,
            a) -> Z.valueOf(Integer.numberOfTrailingZeros(~((1 << a.apply(n - 1).intValueExact()) | (1 << a.apply(n / 2).intValueExact())))));
  }
}
