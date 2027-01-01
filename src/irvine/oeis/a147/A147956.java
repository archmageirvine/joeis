package irvine.oeis.a147;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A147956 All positive integers that are not multiples of any Fibonacci numbers &gt;= 2.
 * @author Gregory Morse
 */
public class A147956 extends FilterSequence {

  /** Construct the sequence. */
  public A147956() {
    super(1, new A000027(), n -> {
      for (int k = 3; ; ++k) {
        final Z fib = Functions.FIBONACCI.z(k);
        if (fib.compareTo(n) > 0) {
          return true;
        }
        if (n.mod(fib).isZero()) {
          return false;
        }
      }
    });
  }
}
