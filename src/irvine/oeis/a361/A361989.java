package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A361989 a(n) is the sum of the Fibonacci numbers missing from the dual Zeckendorf representation of n; a(0) = 0, and for n &gt; 0, a(n) = A022290(A035327(A003754(n+1))).
 * @author Gregory Morse
 */
public class A361989 extends LambdaSequence {

  /** Construct the sequence. */
  public A361989() {
    super(0, n -> {
      final Z word = Zeckendorf.dual(Z.valueOf(n));
      return Zeckendorf.decode(Z.ONE.shiftLeft(word.bitLength()).subtract(1).xor(word));
    });
  }
}
