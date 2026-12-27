package irvine.oeis.a287;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A287219 The numbers which are of the form (a*100 + b*10 + c)*(d*10 + e) = (f*10 + g)*(h*10 + i) (a, b, ... , i are nine digits, 1, 2, ... , 9).
 * @author Georg Fischer, Gregory Morse
 */
public class A287219 extends FiniteSequence {

  /** Construct the sequence. */
  public A287219() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Integer> values = new TreeSet<>();
    final Permutation perm = Permutation.permuter(123456789);
    int[] d;
    while ((d = perm.next()) != null) {
      final int x = (100 * d[0] + 10 * d[1] + d[2]) * (10 * d[3] + d[4]);
      if (x == (10 * d[5] + d[6]) * (10 * d[7] + d[8])) {
        values.add(x);
      }
    }
    for (final int n : values) {
      add(Z.valueOf(n));
    }
  }
}
