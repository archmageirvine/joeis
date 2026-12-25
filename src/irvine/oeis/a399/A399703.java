package irvine.oeis.a399;

import irvine.math.z.Z;
import irvine.oeis.gf.InverseExponentialMoments;

/**
 * A399703 a(0) = 1; a(n) = Sum_{k=0..n-1} (-1)^(n-k-1) * binomial(n,k) * k^(k*(n-k)) * a(k).
 * @author Gregory Morse
 */
public class A399703 extends InverseExponentialMoments {

  /** Construct the sequence. */
  public A399703() {
    super(k -> Z.valueOf(k).pow(k), false);
  }
}
