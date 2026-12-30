package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A278586 Start with X = n^2. Repeatedly replace X with X - ceiling(X/n); a(n) is the number of steps to reach 0.
 * @author Gregory Morse
 */
public class A278586 extends LambdaSequence {

  /** Construct the sequence. */
  public A278586() {
    super(1, n -> {
      Z x = Z.valueOf(n).square();
      long count = 0;
      while (!x.isZero()) {
        x = x.multiply(n - 1).divide(n);
        ++count;
      }
      return Z.valueOf(count);
    });
  }
}
