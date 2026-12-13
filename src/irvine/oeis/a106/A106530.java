package irvine.oeis.a106;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A106530 Least common multiple of all parts in Zeckendorf representation of n.
 * @author Gregory Morse
 */
public class A106530 extends LambdaSequence {

  /** Construct the sequence. */
  public A106530() {
    super(1, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Zeckendorf.indices(word).mapToObj(Functions.FIBONACCI::z).reduce(Z.ONE, Z::lcm);
    });
  }
}
