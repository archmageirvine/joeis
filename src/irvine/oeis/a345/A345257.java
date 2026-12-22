package irvine.oeis.a345;

import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;
import java.util.function.LongFunction;

/**
 * A345257 Tiefenbruck sequence for the game of countably infinitely many hats.
 * @author Gregory Morse
 */
public class A345257 extends EarlierTermRecurrence {

  private static Z term(final long n, final LongFunction<Z> a) {
    final long r = n % 8;
    if (r > 0 && r < 7) {
      return a.apply(r);
    }
    final Z t = a.apply(n / 8);
    return t.signum() < 0 ? t : t.add(3);
  }

  /** Construct the sequence. */
  public A345257() {
    super(0, new long[] {-1, 1, 0, 0, 2, 1, 2}, A345257::term);
  }
}
