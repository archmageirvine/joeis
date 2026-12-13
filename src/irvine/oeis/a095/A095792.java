package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A095792 a(n) = Z(n) - L(n), where Z=A072649 and L=A095791 are lengths of Zeckendorf and lazy Fibonacci representations in binary notation.
 * @author Gregory Morse
 */
public class A095792 extends LambdaSequence {

  /** Construct the sequence. */
  public A095792() {
    super(0, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return Z.valueOf(word.bitLength() - Zeckendorf.dual(Z.valueOf(n)).bitLength());
    });
  }
}
