package irvine.oeis.a325;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A325770 Number of distinct nonempty contiguous subsequences of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A325770 extends HeinzWords {

  /** Construct the sequence. */
  public A325770() {
    super(A325770::count);
  }

  private static Z count(final int[] p) {
    final Set<String> subwords = new HashSet<>();
    for (int i = 0; i < p.length; ++i) {
      for (int j = i + 1; j <= p.length; ++j) {
        subwords.add(Arrays.toString(Arrays.copyOfRange(p, i, j)));
      }
    }
    return Z.valueOf(subwords.size());
  }
}
