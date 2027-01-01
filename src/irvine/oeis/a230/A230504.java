package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A230504 Smallest prime in r(k) = r(k-1) + gcd(k,r(k-1)) with r(1) = n.
 * @author Gregory Morse
 */
public class A230504 extends LambdaSequence {

  /** Construct the sequence. */
  public A230504() {
    super(1, n -> {
      Z r = Z.valueOf(n);
      for (long k = 2; !r.isProbablePrime(); ++k) {
        r = r.add(r.gcd(Z.valueOf(k)));
      }
      return r;
    });
  }
}
