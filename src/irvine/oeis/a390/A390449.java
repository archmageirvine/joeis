package irvine.oeis.a390;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A390449 Heinz number of first sums of prime indices of n.
 * @author Gregory Morse
 */
public class A390449 extends HeinzWords {

  /** Construct the sequence. */
  public A390449() {
    super(p -> {
      Z res = Z.ONE;
      for (int k = p.length - 2; k >= 0; --k) {
        res = res.multiply(Functions.PRIME.z((long) p[k] + p[k + 1]));
      }
      return res;
    });
  }
}
