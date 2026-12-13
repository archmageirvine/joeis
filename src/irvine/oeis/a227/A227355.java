package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A227355 Product of run lengths in Zeckendorf representation of n.
 * @author Gregory Morse
 */
public class A227355 extends LambdaSequence {

  /** Construct the sequence. */
  public A227355() {
    super(0, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Zeckendorf.runProduct(word);
    });
  }
}
