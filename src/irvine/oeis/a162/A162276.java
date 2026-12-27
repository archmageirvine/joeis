package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A162276 a(n) = the smallest positive multiple of n such that, when n and a(n) are written in binary, each has a different number of 1's.
 * @author Gregory Morse
 */
public class A162276 extends LambdaSequence {

  /** Construct the sequence. */
  public A162276() {
    super(1, n -> {
      Z m = Z.valueOf(n);
      while (m.bitCount() == Long.bitCount(n)) {
        m = m.add(n);
      }
      return m;
    });
  }
}
