package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A102821 Numbers n for which the square excess of n-th prime is prime.
 * @author Gregory Morse
 */
public class A102821 extends FilterSequence {

  /** Construct the sequence. */
  public A102821() {
    super(0, new A000027(), k -> {
      final Z p = Functions.PRIME.z(k);
      return p.subtract(p.sqrt().square()).isProbablePrime();
    });
  }
}
