package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A216176 Inner product of the Zeckendorf binary representation of n and its reverse.
 * @author Gregory Morse
 */
public class A216176 extends LambdaSequence {

  /** Construct the sequence. */
  public A216176() {
    super(1, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.valueOf(word.and(Functions.REVERSE.z(2, word)).bitCount());
    });
  }
}
