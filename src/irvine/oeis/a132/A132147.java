package irvine.oeis.a132;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A132147 Numbers that are the sum of a prime number and a positive Fibonacci number.
 * @author Gregory Morse
 */
public class A132147 extends FilterSequence {

  /** Construct the sequence. */
  public A132147() {
    super(1, new A000027(), n -> {
      for (int k = 2; ; ++k) {
        final Z d = n.subtract(Functions.FIBONACCI.z(k));
        if (d.compareTo(Z.TWO) < 0) {
          return false;
        }
        if (d.isProbablePrime()) {
          return true;
        }
      }
    });
  }
}
