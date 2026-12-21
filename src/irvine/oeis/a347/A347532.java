package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347532 a(n) is the sum of the nonpowers of 2 in the 3x+1 sequence that starts at n.
 * @author Gregory Morse
 */
public class A347532 extends LambdaSequence {

  /** Construct the sequence. */
  public A347532() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (Z k = Z.valueOf(n); !k.isOne(); k = Functions.COLLATZ.z(k)) {
        if (k.bitCount() != 1) {
          sum = sum.add(k);
        }
      }
      return sum;
    });
  }
}
