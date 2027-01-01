package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A118959 Non-palindromic numbers which are divisible by their reversal.
 * @author Gregory Morse
 */
public class A118959 extends FilterSequence {

  /** Construct the sequence. */
  public A118959() {
    super(1, new A000027(), n -> {
      final Z r = Functions.REVERSE.z(n);
      return !n.equals(r) && n.mod(r).isZero();
    });
  }
}
