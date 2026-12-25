package irvine.oeis.a120;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A120696 Numbers whose factorial representation contains no zeros and each digit is at most one larger than the largest following digit.
 * @author Gregory Morse
 */
public class A120696 extends FilterSequence {

  /** Construct the sequence. */
  public A120696() {
    super(0, new A001477(), A120696::valid);
  }

  private static boolean valid(final Z n) {
    if (n.isZero()) {
      return true;
    }
    final List<Z> d = ZUtils.factorialBaseList(n);
    int max = 0;
    for (int k = d.size() - 1; k >= 0; --k) {
      final int x = d.get(k).intValueExact();
      if (x == 0 || x > max + 1) {
        return false;
      }
      max = Math.max(max, x);
    }
    return true;
  }
}
