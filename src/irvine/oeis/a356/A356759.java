package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a057.A057889;

/**
 * A356759 Bit-reverse the odd part of the dual Zeckendorf representation of n: a(n) = A022290(A057889(A003754(n+1))).
 * @author Gregory Morse
 */
public class A356759 extends LambdaSequence {

  private static final A057889 BIT_REVERSE = new A057889();

  /** Construct the sequence. */
  public A356759() {
    super(0, n -> {
      final Z word = Zeckendorf.dual(Z.valueOf(n));
      return Zeckendorf.decode(BIT_REVERSE.a(word));
    });
  }
}
