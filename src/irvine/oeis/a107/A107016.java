package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A107016 Number of odd terms in Zeckendorf representation of n.
 * @author Gregory Morse
 */
public class A107016 extends LambdaSequence {

  /** Construct the sequence. */
  public A107016() {
    super(1, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.valueOf(Zeckendorf.indices(word).filter(k -> k % 3 != 0).count());
    });
  }
}
