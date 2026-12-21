package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A400304 a(0) = 1; a(n) = Sum_{k=1..n} 4^(k-1) * binomial(n+k,k) * a(n-k).
 * @author Gregory Morse
 */
public class A400304 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A400304() {
    super((n, k) -> n + k, (n, k) -> k, (n, k) -> Z.valueOf(4).pow(k - 1));
  }
}
