package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A334189 Positive solutions m of the Diophantine equation x * (x+1) * (x+2) = y * (y+1) * (y+2) * (y+3) = m.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A334189 extends FiniteSequence {

  /** Construct the sequence. */
  public A334189() {
    super(1, FINITE, new int[0]);
    // Boyd and Kisilevsky proved that there are precisely three positive solutions.
    long x = 1;
    int count = 0;
    for (long y = 1; count < 3; ++y) {
      final long m = y * (y + 1) * (y + 2) * (y + 3);
      while (x * (x + 1) * (x + 2) < m) {
        ++x;
      }
      if (x * (x + 1) * (x + 2) == m) {
        add(Z.valueOf(m));
        ++count;
      }
    }
  }
}
