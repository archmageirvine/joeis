package irvine.oeis.a355;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A355702 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared that has the same number of prime divisors as the sum a(n-2) + a(n-1).
 * @author Gregory Morse
 */
public class A355702 extends LeastUnusedMultipleSequence {

  private final Map<Long, Z> mFirst = new HashMap<>();

  protected long count(final Z n) {
    return Functions.BIG_OMEGA.l(n);
  }

  /** Construct the sequence. */
  public A355702() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final long d = count(i.add(j));
    Z t = mFirst.getOrDefault(d, Z.TWO);
    while (used(t) || count(t) != d) {
      t = t.add(1);
    }
    mFirst.put(d, t);
    return t;
  }
}
