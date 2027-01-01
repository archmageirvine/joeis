package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.recur.BinomialKernelSequence;

/**
 * A392532 G.f. A(x) satisfies: A(x) = 1 + x * A(2*x/(1 - x)^2) / (1 - x)^2.
 * @author Gregory Morse
 */
public class A392532 extends BinomialKernelSequence {

  /** Construct the sequence. */
  public A392532() {
    super((n, k) -> 2 * n - k, (n, k) -> k - 1, (n, k) -> Z.ONE.shiftLeft(n - k));
  }
}
