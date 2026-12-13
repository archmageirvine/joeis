package irvine.oeis.a207;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A207872 Denominator of Z(n,1/2), where Z(n,x) is the n-th Zeckendorf polynomial.
 * @author Gregory Morse
 */
public class A207872 extends LambdaSequence {

  /** Construct the sequence. */
  public A207872() {
    super(1, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.ONE.shiftLeft(word.bitLength() - 1);
    });
  }
}
