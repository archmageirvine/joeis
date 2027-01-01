package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A130334 Smallest m&gt;n such that the m-th and n-th triangular numbers are coprime.
 * @author Gregory Morse
 */
public class A130334 extends LambdaSequence {

  /** Construct the sequence. */
  public A130334() {
    super(1, n -> {
      final Z t = Functions.TRIANGULAR.z(n);
      long k = n;
      while (!Functions.TRIANGULAR.z(++k).gcd(t).equals(Z.ONE)) {
        // Search for the first coprime triangular number.
      }
      return Z.valueOf(k);
    });
  }
}
