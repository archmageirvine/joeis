package irvine.oeis.a207;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A207873
 * @author Gregory Morse
 */
public class A207873 extends LambdaSequence {

  /** Construct the sequence. */
  public A207873() {
    super(1, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Functions.REVERSE.z(2, word);
    });
  }
}
