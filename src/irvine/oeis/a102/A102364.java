package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A102364
 * @author Gregory Morse
 */
public class A102364 extends LambdaSequence {

  /** Construct the sequence. */
  public A102364() {
    super(0, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.valueOf(word.bitLength() - word.bitCount());
    });
  }
}
