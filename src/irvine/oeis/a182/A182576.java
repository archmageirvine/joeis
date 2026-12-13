package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A182576 Number of 1's in the Zeckendorf representation of n^2.
 * @author Gregory Morse
 */
public class A182576 extends LambdaSequence {

  /** Construct the sequence. */
  public A182576() {
    super(0, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n).square());
      return Z.valueOf(word.bitCount());
    });
  }
}
