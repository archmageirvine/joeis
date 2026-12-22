package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A400622 a(0) = 1; a(n) = Sum_{k=1..n} binomial(2*n+k,k) * a(n-k).
 * @author Gregory Morse
 */
public class A400622 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A400622() {
    super((n, k) -> 2 * n + k, (n, k) -> k, (n, k) -> Z.ONE);
  }
}
