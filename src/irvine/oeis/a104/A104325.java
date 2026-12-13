package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A104325 Number of runs of equal bits in the dual Zeckendorf representation of n (A104326).
 * @author Gregory Morse
 */
public class A104325 extends LambdaSequence {

  /** Construct the sequence. */
  public A104325() {
    super(0, n -> {
      final Z word = Zeckendorf.dual(Z.valueOf(n));
      return Z.valueOf(Math.max(1, word.xor(word.shiftRight(1)).bitCount()));
    });
  }
}
