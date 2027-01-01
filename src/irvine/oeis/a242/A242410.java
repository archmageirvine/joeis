package irvine.oeis.a242;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A242410 a(1)=1 and for n&gt;1, a(n) is the smallest number greater than a(n-1) such that a(n) is not divisible by a(d) for any divisor d of n (except 1 and n).
 * @author Gregory Morse
 */
public class A242410 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A242410() {
    super(1, new long[] {1}, (n, earlier) -> {
      final Z[] ds = Jaguar.factor(n).divisorsSorted();
      Z k = earlier.apply(n - 1);
      while (true) {
        k = k.add(1);
        int j = 1;
        while (j < ds.length - 1 && !k.mod(earlier.apply(ds[j].longValue())).isZero()) {
          ++j;
        }
        if (j == ds.length - 1) {
          return k;
        }
      }
    });
  }
}
