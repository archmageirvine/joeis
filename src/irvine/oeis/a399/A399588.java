package irvine.oeis.a399;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A399588 a(0) = 1; a(n) = Sum_{k=1..n} (-1)^(k+1) * binomial(3*n-2*k,k) * 2^(k*(n-k)) * a(n-k).
 * @author Gregory Morse
 */
public class A399588 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A399588() {
    super((n, k) -> 3 * n - 2 * k, (n, k) -> k, (n, k) -> Z.NEG_ONE.pow(k + 1).shiftLeft(k * (n - k)));
  }
}
