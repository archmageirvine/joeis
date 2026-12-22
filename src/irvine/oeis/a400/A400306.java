package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A400306 a(0) = 1; a(n) = Sum_{k=1..n} k^(k-1) * binomial(n+k,k) * a(n-k).
 * @author Gregory Morse
 */
public class A400306 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A400306() {
    super((n, k) -> n + k, (n, k) -> k, (n, k) -> Z.valueOf(k).pow(k - 1));
  }
}
