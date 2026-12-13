package irvine.oeis.a106;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A106027 Smallest m &gt; n such that the Zeckendorf partition of m contains that of n.
 * @author Gregory Morse
 */
public class A106027 extends LambdaSequence {

  /** Construct the sequence. */
  public A106027() {
    super(1, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.valueOf(n).add(Functions.FIBONACCI.z(word.or(word.shiftLeft(1)).or(word.shiftRight(1)).not().getLowestSetBit() + 2));
    });
  }
}
