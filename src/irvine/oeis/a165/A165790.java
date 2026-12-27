package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165790 a(n) = the smallest positive multiple, k, of n that when written in binary, and leading 0's of k are ignored, contains the reversal of the digits of binary n.
 * @author Gregory Morse
 */
public class A165790 extends LambdaSequence {

  /** Construct the sequence. */
  public A165790() {
    super(1, n -> {
      final String target = new StringBuilder(Long.toBinaryString(n)).reverse().toString();
      final Z divisor = Z.valueOf(n);
      Z m = divisor;
      while (!m.toString(2).contains(target)) {
        m = m.add(divisor);
      }
      return m;
    });
  }
}
