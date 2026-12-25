package irvine.oeis.a319;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A319247 Irregular triangle whose n-th row lists the strict integer partition whose Heinz number is the n-th squarefree number.
 * @author Gregory Morse
 */
public class A319247 extends HeinzWords {

  /** Construct the sequence. */
  public A319247() {
    super(1, p -> distinct(p) ? Arrays.stream(p).mapToObj(Z::valueOf).toArray(Z[]::new) : new Z[0]);
  }

  private static boolean distinct(final int[] p) {
    for (int k = 1; k < p.length; ++k) {
      if (p[k] == p[k - 1]) {
        return false;
      }
    }
    return true;
  }
}
