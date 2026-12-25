package irvine.oeis.a348;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A348565 Numbers with factorial base expansion (d(1), ..., d(k)) such that, for i = 1..k, either d(i) &gt; 0 and d(d(i)) = i or d(i) = 0.
 * @author Gregory Morse
 */
public class A348565 extends FilterSequence {

  /** Construct the sequence. */
  public A348565() {
    super(1, new A001477(), A348565::valid);
  }

  private static boolean valid(final Z n) {
    final List<Z> d = ZUtils.factorialBaseList(n);
    for (int k = 0; k < d.size(); ++k) {
      final int x = d.get(k).intValueExact();
      if (x != 0 && d.get(x - 1).intValueExact() != k + 1) {
        return false;
      }
    }
    return true;
  }
}
