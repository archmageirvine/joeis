package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A361989
 * @author Gregory Morse
 */
public class A361989 extends LambdaSequence {

  /** Construct the sequence. */
  public A361989() {
    super(0, n -> {
      final Z word = Zeckendorf.dual(Z.valueOf(n));
      return Zeckendorf.decode(Z.ONE.shiftLeft(word.bitLength()).subtract(1).xor(word));
    });
  }
}
