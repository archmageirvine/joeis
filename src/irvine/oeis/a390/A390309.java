package irvine.oeis.a390;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A390309 Heinz number of first sums minus 1 of the 1-prepended prime indices of n.
 * @author Gregory Morse
 */
public class A390309 extends HeinzWords {

  /** Construct the sequence. */
  public A390309() {
    super(p -> {
      Z res = Z.ONE;
      for (int k = p.length - 1; k >= 0; --k) {
        res = res.multiply(Functions.PRIME.z(k == p.length - 1 ? p[k] : (long) p[k] + p[k + 1] - 1));
      }
      return res;
    });
  }
}
