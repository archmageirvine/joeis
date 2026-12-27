package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a168.A168380;

/**
 * A138723 Atomic numbers of the periodic table of the elements, read downwards along 18 columns, up to the 5th period.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A138723 extends FiniteSequence {

  /** Construct the sequence. */
  public A138723() {
    super(1, FINITE, new Z[0]);
    final A168380 seq = new A168380();
    final int[] ends = new int[7];
    for (int k = 1; k < ends.length; ++k) {
      ends[k] = seq.next().intValue();
    }
    for (int g = 1; g <= 18; ++g) {
      for (int n = 1; n <= 5; ++n) {
        if (n == 1) {
          if (g == 1 || g == 18) {
            add(g == 1 ? Z.ONE : Z.TWO);
          }
        } else if (g <= 2) {
          add(Z.valueOf(ends[n] - 2 + g));
        } else if (g >= 13 || n >= 4) {
          add(Z.valueOf(ends[n + 1] - 20 + g));
        }
      }
    }
  }
}
