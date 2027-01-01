package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A176600 Numbers n such that concatenations n//13 and n//31 are consecutive primes.
 * @author Gregory Morse
 */
public class A176600 extends FilterSequence {

  /** Construct the sequence. */
  public A176600() {
    super(1, new A000027(), k -> {
      final Z p = k.multiply(100).add(13);
      return p.isProbablePrime() && Functions.NEXT_PRIME.z(p).equals(p.add(18));
    });
  }
}
