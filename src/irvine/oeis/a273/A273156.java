package irvine.oeis.a273;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A273156 Product of all parts in Zeckendorf representation of n.
 * @author Gregory Morse
 */
public class A273156 extends LambdaSequence {

  /** Construct the sequence. */
  public A273156() {
    super(0, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return word.isZero() ? Z.ZERO : Zeckendorf.indices(word).mapToObj(Functions.FIBONACCI::z).reduce(Z.ONE, Z::multiply);
    });
  }
}
