package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A095734 Asymmetricity-index for Zeckendorf-expansion A014417(n) of n.
 * @author Gregory Morse
 */
public class A095734 extends LambdaSequence {

  /** Construct the sequence. */
  public A095734() {
    super(0, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.valueOf(word.xor(Functions.REVERSE.z(2, word)).bitCount() / 2);
    });
  }
}
