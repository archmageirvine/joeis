package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A400303 a(0) = 1; a(n) = Sum_{k=1..n} 3^(k-1) * binomial(n+k,k) * a(n-k).
 * @author Gregory Morse
 */
public class A400303 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A400303() {
    super((n, k) -> n + k, (n, k) -> k, (n, k) -> Z.THREE.pow(k - 1));
  }
}
