package irvine.oeis.a123;

import irvine.math.z.Z;

/**
 * A123089 a(1)=1. For n&gt;=2, a(n) = n + (largest divisor of n which occurs among the earlier terms of the sequence).
 * @author Gregory Morse
 */
public class A123089 extends A123090 {

  @Override
  protected Z start(final long n, final Z previous) {
    return Z.valueOf(n);
  }
}
