package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A400623 a(0) = 1; a(n) = Sum_{k=1..n} binomial(3*n+k,k) * a(n-k).
 * @author Gregory Morse
 */
public class A400623 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A400623() {
    super((n, k) -> 3 * n + k, (n, k) -> k, (n, k) -> Z.ONE);
  }
}
