package irvine.oeis.a329;

import java.util.Arrays;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329747 Runs-resistance of the sequence of prime indices of n.
 * @author Gregory Morse
 */
public class A329747 extends LambdaSequence {
  /** Construct the sequence. */
  public A329747() {
    super(1, n -> resistance(PrimeIndexProfiles.parts(Z.valueOf(n))));
  }

  private static Z resistance(Z[] parts) {
    long steps = 0;
    while (parts.length > 1) {
      final Z[] next = new Z[parts.length];
      int count = 0;
      for (int j = 0; j < parts.length;) {
        int end = j + 1;
        while (end < parts.length && parts[j].equals(parts[end])) {
          ++end;
        }
        next[count++] = Z.valueOf(end - j);
        j = end;
      }
      parts = Arrays.copyOf(next, count);
      ++steps;
    }
    return Z.valueOf(steps);
  }
}
