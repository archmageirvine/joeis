package irvine.oeis.a398;

import irvine.math.z.Z;
import irvine.oeis.gf.InverseExponentialMoments;

/**
 * A398633 a(0) = 1; a(n) = Sum_{k=0..n-1} (-1)^(n-k-1) * binomial(n,k) * (k+1)^(k*(n-k)) * a(k).
 * @author Gregory Morse
 */
public class A398633 extends InverseExponentialMoments {

  /** Construct the sequence. */
  public A398633() {
    super(k -> Z.valueOf(k + 1).pow(k), false);
  }
}
