package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A095792
 * @author Gregory Morse
 */
public class A095792 extends LambdaSequence {

  /** Construct the sequence. */
  public A095792() {
    super(0, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.valueOf(word.bitLength() - Zeckendorf.dual(Z.valueOf(n)).bitLength());
    });
  }
}
