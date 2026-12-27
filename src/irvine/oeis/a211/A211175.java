package irvine.oeis.a211;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;
import java.util.Collections;
import java.util.TreeSet;
import java.util.function.LongFunction;

/**
 * A211175 Triangle read by rows: row n gives, in increasing order, the prime divisors of all the composites of the form k^2 + 1 between the two primes A002496(n) and A002496(n+1).
 * @author Gregory Morse
 */
public class A211175 extends DivisorRows {

  /** Construct the sequence. */
  public A211175() {
    super(2, 1, new RowGenerator());
  }

  private static final class RowGenerator implements LongFunction<Z[]> {
    private long mK = 1;

    @Override
    public Z[] apply(final long ignored) {
      final TreeSet<Z> row = new TreeSet<>();
      while (true) {
        final Z v = Z.valueOf(++mK).square().add(1);
        if (v.isProbablePrime()) {
          return row.toArray(new Z[0]);
        }
        Collections.addAll(row, Jaguar.factor(v).toZArray());
      }
    }
  }
}
