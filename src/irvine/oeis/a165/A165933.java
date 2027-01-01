package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165933 Least integer, k, whose value is n in A165413.
 * @author Gregory Morse
 */
public class A165933 extends LambdaSequence {

  /** Construct the sequence. */
  public A165933() {
    super(1, n -> {
      // Minimum length uses each run length 1,...,n once.
      // Minimize lexicographically: shortest ones, longest zeros.
      Z res = Z.ZERO;
      long lo = 1;
      long hi = n;
      while (lo <= hi) {
        res = res.add(1).shiftLeft(lo++).subtract(1);
        if (lo <= hi) {
          res = res.shiftLeft(hi--);
        }
      }
      return res;
    });
  }
}
