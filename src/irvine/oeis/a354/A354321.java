package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A354321 Digit above the least significant 01 digit pair in the Zeckendorf representation of n.
 * @author Gregory Morse
 */
public class A354321 extends LambdaSequence {

  /** Construct the sequence. */
  public A354321() {
    super(1, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return word.testBit(word.getLowestSetBit() + 2) ? Z.ONE : Z.ZERO;
    });
  }
}
