package irvine.oeis.a039;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A039943 Every integer eventually goes to one of these under the "x goes to sum of squares of digits of x" map.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A039943 extends FiniteSequence {

  /** Construct the sequence. */
  public A039943() {
    super(0, FINITE, new Z[0]);
    // The map decreases above 3 * 81. Iterating this many times
    // from every point of the invariant interval leaves just cycles.
    final BitSet cycles = new BitSet();
    for (int n = 0; n <= 243; ++n) {
      int t = n;
      for (int k = 0; k <= 243; ++k) {
        int sum = 0;
        while (t != 0) {
          final int d = t % 10;
          sum += d * d;
          t /= 10;
        }
        t = sum;
      }
      cycles.set(t);
    }
    cycles.stream().forEach(n -> add(Z.valueOf(n)));
  }
}
