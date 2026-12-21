package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A360722 a(n) is the sum of infinitary divisors of n that are powerful (A001694).
 * @author Gregory Morse
 */
public class A360722 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A360722() {
    super(1, (p, e) -> {
      Z sum = Z.ZERO;
      for (int k = 0; k <= e; ++k) {
        if ((k & e) == k && k != 1) {
          sum = sum.add(p.pow(k));
        }
      }
      return sum;
    });
  }
}
