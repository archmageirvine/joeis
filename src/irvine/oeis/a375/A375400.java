package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A375400 Heinz number of the multiset of minima of maximal anti-runs in the weakly increasing prime indices of n.
 * @author Gregory Morse
 */
public class A375400 extends HeinzWords {

  /** Construct the sequence. */
  public A375400() {
    super(p -> {
      Z res = Z.ONE;
      for (int k = p.length - 1; k >= 0; --k) {
        if (k == p.length - 1 || p[k] == p[k + 1]) {
          res = res.multiply(Functions.PRIME.z(p[k]));
        }
      }
      return res;
    });
  }
}
