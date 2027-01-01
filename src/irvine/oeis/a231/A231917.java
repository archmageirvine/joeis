package irvine.oeis.a231;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A231917 Numbers n such that 16*n^2 + 10*n + 1 divides 2^n - 1.
 * @author Gregory Morse
 */
public class A231917 extends FilterSequence {

  /** Construct the sequence. */
  public A231917() {
    super(1, new A001477(), k -> k.isZero() || Z.TWO.modPow(k, k.square().multiply(16).add(k.multiply(10)).add(1)).isOne());
  }
}
