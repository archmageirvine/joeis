package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381700 a(n) is the smallest multiple k*n that contains all the distinct digits of n, where k &gt; 0 must have at least one digit &gt; 1.
 * @author Gregory Morse
 */
public class A381700 extends LambdaSequence {

  /** Construct the sequence. */
  public A381700() {
    super(1, n -> {
      final int mask = Functions.SYNDROME.i(n);
      final Z step = Z.valueOf(n);
      Z value = step;
      Z k = Z.ONE;
      do {
        value = value.add(step);
        k = k.add(1);
      } while (Functions.DIGIT_MAX.i(k) < 2 || (Functions.SYNDROME.i(value) & mask) != mask);
      return value;
    });
  }
}
