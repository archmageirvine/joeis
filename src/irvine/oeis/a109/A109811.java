package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.string.EditDist;

/**
 * A109811 Triangular numbers (A000217) at Levenshtein distance 1 from another triangular number when considered as a decimal string.
 * @author Gregory Morse
 */
public class A109811 extends Sequence1 {

  private long mN = -1;

  @Override
  public Z next() {
    while (true) {
      final Z t = Functions.TRIANGULAR.z(++mN);
      final String s = t.toString();
      for (long k = 0; ; ++k) {
        final String other = Functions.TRIANGULAR.z(k).toString();
        if (other.length() > s.length() + 1) {
          break;
        }
        if (EditDist.editDistance(s, other) == 1) {
          return t;
        }
      }
    }
  }
}
