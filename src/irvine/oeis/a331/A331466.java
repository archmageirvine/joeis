package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A331466 The number of common terms in the Zeckendorf and dual Zeckendorf representations of n.
 * @author Gregory Morse
 */
public class A331466 extends LambdaSequence {

  /** Construct the sequence. */
  public A331466() {
    super(0, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.valueOf(word.and(Zeckendorf.dual(Z.valueOf(n))).bitCount());
    });
  }
}
