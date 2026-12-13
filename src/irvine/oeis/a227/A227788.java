package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A227788 Sum of indices of Fibonacci numbers in Zeckendorf representation of n, assuming the units place is Fibonacci(2).
 * @author Gregory Morse
 */
public class A227788 extends LambdaSequence {

  /** Construct the sequence. */
  public A227788() {
    super(0, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.valueOf(Zeckendorf.indices(word).asLongStream().sum());
    });
  }
}
