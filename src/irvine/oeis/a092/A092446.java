package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A092446 Numbers k such that if P = 10*k^2+1, then P, P+6, P+12 and P+18 are all primes.
 * @author Gregory Morse
 */
public class A092446 extends FilterSequence {

  /** Construct the sequence. */
  public A092446() {
    super(1, new A000027(), k -> {
      final Z p = k.square().multiply(10).add(1);
      return p.isProbablePrime() && p.add(6).isProbablePrime() && p.add(12).isProbablePrime() && p.add(18).isProbablePrime();
    });
  }
}
