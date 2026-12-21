package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A159999 Number of numbers not greater than n occurring in Collatz (3x+1) trajectory starting with n.
 * @author Gregory Morse
 */
public class A159999 extends LambdaSequence {

  /** Construct the sequence. */
  public A159999() {
    super(1, n -> {
      long count = 1;
      Z x = Z.valueOf(n);
      while (!x.equals(Z.ONE)) {
        x = Functions.COLLATZ.z(x);
        if (x.compareTo(n) <= 0) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
