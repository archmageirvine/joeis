package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A387423 The length of binary expansion of n minus the length of the maximal common prefix of the binary expansions of n and sigma(n), where sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A387423 extends LambdaSequence {

  /** Construct the sequence. */
  public A387423() {
    super(1, k -> {
      final Z n = Z.valueOf(k);
      final Z s = Functions.SIGMA1.z(n);
      return Z.valueOf(n.xor(s.shiftRight(s.bitLength() - n.bitLength())).bitLength());
    });
  }
}
