package irvine.oeis.a207;

import irvine.math.z.FibonacciWord;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;

/**
 * A207869 a(n) = Z(n,-1), where Z(n,x) is the n-th Zeckendorf polynomial.
 * @author Gregory Morse
 */
public class A207869 extends LambdaSequence {

  /** Construct the sequence. */
  public A207869() {
    super(1, n -> {
      final Z word = Zeckendorf.encode(Z.valueOf(n));
      return FibonacciWord.atMinusOne(word);
    });
  }
}
