package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A227789
 * @author Gregory Morse
 */
public class A227789 extends LambdaSequence {

  /** Construct the sequence. */
  public A227789() {
    super(0, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.valueOf(Zeckendorf.indices(word).map(k -> k == 2 ? 1 : k).asLongStream().sum());
    });
  }
}
