package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A128234 Values of n such that the average of p(n) and p(p(n)), where p(k) denotes the k-th prime, is prime.
 * @author Gregory Morse
 */
public class A128234 extends FilterSequence {

  /** Construct the sequence. */
  public A128234() {
    super(2, new A000027(), k -> {
      final Z p = Functions.PRIME.z(k);
      final Z s = p.add(Functions.PRIME.z(p));
      return s.isEven() && s.divide2().isProbablePrime();
    });
  }
}
