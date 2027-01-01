package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A124455 Numbers n such that 24n divides the sum of the first 24n nonzero Fibonacci numbers.
 * @author Gregory Morse
 */
public class A124455 extends FilterSequence {

  /** Construct the sequence. */
  public A124455() {
    super(1, new A000027(), k -> {
      final Z m = k.multiply(24);
      return Functions.FIBONACCI.z(m.add(2)).subtract(1).mod(m).isZero();
    });
  }
}
