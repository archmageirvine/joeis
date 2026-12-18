package irvine.oeis.a403;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A403312 allocated for Jos\u00e9 Mar\u00eda Grau Ribas.
 * @author Sean A. Irvine
 */
public class A403312 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A403312() {
    super(1, k -> {
      long sum = 0;
      for (final Z p : Jaguar.factor(k).toZArray()) {
        final long v = k / p.longValue();
        sum += v * v;
        sum %= k;
      }
      return sum == k - 1;
    });
  }
}

