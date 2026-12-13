package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A107015 Number of even terms in Zeckendorf representation of n.
 * @author Gregory Morse
 */
public class A107015 extends LambdaSequence {

  /** Construct the sequence. */
  public A107015() {
    super(1, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.valueOf(Zeckendorf.indices(word).filter(k -> k % 3 == 0).count());
    });
  }
}
