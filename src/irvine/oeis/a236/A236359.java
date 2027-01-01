package irvine.oeis.a236;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A236359 Pseudoperfect (or semiperfect) numbers in which a sum of contiguous proper divisors of n equals n.
 * @author Gregory Morse
 */
public class A236359 extends FilterSequence {

  /** Construct the sequence. */
  public A236359() {
    super(1, new A000027(), n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z sum = Z.ZERO;
      int start = 0;
      for (int k = 0; k < d.length - 1; ++k) {
        sum = sum.add(d[k]);
        while (sum.compareTo(n) > 0) {
          sum = sum.subtract(d[start++]);
        }
        if (sum.equals(n)) {
          return true;
        }
      }
      return false;
    });
  }
}
