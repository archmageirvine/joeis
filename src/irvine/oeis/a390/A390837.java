package irvine.oeis.a390;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A390837 G.f. A(x) satisfies: A(x) = 1 + x * A(2*x/(1 - x)^2) / (1 - x).
 * @author Gregory Morse
 */
public class A390837 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A390837() {
    super((n, k) -> 2 * n - k - 1, (n, k) -> k - 1, (n, k) -> Z.ONE.shiftLeft(n - k));
  }
}
