package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a224.A224078;

/**
 * A332241 Indices of A224078(n) in A025487.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A332241 extends FiniteSequence {

  /** Construct the sequence. */
  public A332241() {
    super(1, FINITE, new int[0]);
    final A224078 numbers = new A224078();
    Z target;
    while ((target = numbers.next()) != null) {
      add(Z.valueOf(count(target, 1)));
    }
  }

  // Count products of nondecreasing primorials (A025487), including 1.
  private long count(final Z limit, final int start) {
    long count = 1;
    for (int k = start; ; ++k) {
      final Z p = Functions.PRIMORIAL_COUNT.z(k);
      if (p.compareTo(limit) > 0) {
        return count;
      }
      count += count(limit.divide(p), k);
    }
  }
}
