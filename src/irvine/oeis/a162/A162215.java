package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A162215 a(n) is the smallest multiple of n that is greater than 2n and contains the same number of 1's in its binary representation as n contains.
 * @author Gregory Morse
 */
public class A162215 extends LambdaSequence {

  /** Construct the sequence. */
  public A162215() {
    super(1, n -> {
      Z m = Z.valueOf(n).multiply(3);
      while (m.bitCount() != Long.bitCount(n)) {
        m = m.add(n);
      }
      return m;
    });
  }
}
