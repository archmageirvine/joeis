package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A245470 Smallest multiple of n such that, when expressed in binary, in the string of bits the binary representation of n occurs after the n-1 most significant bits.
 * @author Gregory Morse
 */
public class A245470 extends LambdaSequence {

  /** Construct the sequence. */
  public A245470() {
    super(1, n -> {
      if (n == 1) {
        return Z.ONE;
      }
      final Z m = Z.valueOf(n);
      final Z odd = m.makeOdd();
      final Z prefix = Z.ONE.shiftLeft(n - 2).add(odd).subtract(1).divide(odd).multiply(odd);
      return prefix.shiftLeft(m.bitLength()).add(m);
    });
  }
}
