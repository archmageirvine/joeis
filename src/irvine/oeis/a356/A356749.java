package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A356749 a(n) is the number of trailing 1's in the dual Zeckendorf representation of n (A104326).
 * @author Gregory Morse
 */
public class A356749 extends LambdaSequence {

  /** Construct the sequence. */
  public A356749() {
    super(0, n -> {
      final Z word = Zeckendorf.dual(Z.valueOf(n));
      return Z.valueOf(word.add(1).getLowestSetBit());
    });
  }
}
