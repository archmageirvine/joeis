package irvine.oeis.a351;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A351897 Numbers that in factorial-base representation have digits with an alternating parity.
 * @author Gregory Morse
 */
public class A351897 extends FilterSequence {

  /** Construct the sequence. */
  public A351897() {
    super(1, new A001477(), A351897::valid);
  }

  private static boolean valid(final Z n) {
    final List<Z> d = ZUtils.factorialBaseList(n);
    for (int j = 1; j < d.size(); ++j) {
      if (d.get(j - 1).isOdd() == d.get(j).isOdd()) {
        return false;
      }
    }
    return true;
  }
}
