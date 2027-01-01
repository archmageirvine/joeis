package irvine.oeis.a253;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A253266 Numbers such that the minimum distance between divisors of n occurs only between composite numbers.
 * @author Gregory Morse
 */
public class A253266 extends FilterSequence {

  /** Construct the sequence. */
  public A253266() {
    super(1, new A002808(), n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z min = n;
      boolean ok = false;
      for (int k = 1; k < d.length; ++k) {
        final Z gap = d[k].subtract(d[k - 1]);
        final int cmp = gap.compareTo(min);
        if (cmp <= 0) {
          ok = (cmp < 0 || ok) && COMPOSITE.test(d[k - 1]) && COMPOSITE.test(d[k]);
          min = gap;
        }
      }
      return ok;
    });
  }
}
