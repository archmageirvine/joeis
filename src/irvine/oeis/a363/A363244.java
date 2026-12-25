package irvine.oeis.a363;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A363244 Numbers that in primorial-base representation have digits with an alternating parity.
 * @author Gregory Morse
 */
public class A363244 extends FilterSequence {

  /** Construct the sequence. */
  public A363244() {
    super(1, new A001477(), A363244::alternates);
  }

  private static boolean alternates(final Z n) {
    final List<Z> d = PrimorialDigits.digits(n);
    for (int j = 1; j < d.size(); ++j) {
      if (d.get(j - 1).isOdd() == d.get(j).isOdd()) {
        return false;
      }
    }
    return true;
  }
}
