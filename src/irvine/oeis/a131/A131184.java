package irvine.oeis.a131;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A131184 Table T(n,m): the length of the sequence b(1)=n, b(2)=m, b(i) = b(i-1)*b(i-2) mod 10 up to the end of b's first cycle.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A131184 extends FiniteSequence {

  /** Construct the sequence. */
  public A131184() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 9; ++n) {
      for (int m = 1; m <= 9; ++m) {
        final BitSet seen = new BitSet();
        int a = n;
        int b = m;
        while (!seen.get(10 * a + b)) {
          seen.set(10 * a + b);
          final int c = a * b % 10;
          a = b;
          b = c;
        }
        add(Z.valueOf(seen.cardinality()));
      }
    }
  }
}
