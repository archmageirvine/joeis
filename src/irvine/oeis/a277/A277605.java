package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A277605 Numbers not in a Fibonacci sequence starting with two 1-digit numbers.
 * @author Gregory Morse
 */
public class A277605 extends FilterSequence {

  /** Construct the sequence. */
  public A277605() {
    super(1, new A000027(), n -> {
      if (n.compareTo(Z.TEN) < 0) {
        return false;
      }
      for (int i = 1; i < 10; ++i) {
        for (int j = 1; j < 10; ++j) {
          Z a = Z.valueOf(i);
          Z b = Z.valueOf(j);
          while (b.compareTo(n) < 0) {
            final Z t = a.add(b);
            a = b;
            b = t;
          }
          if (b.equals(n)) {
            return false;
          }
        }
      }
      return true;
    });
  }
}
