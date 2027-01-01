package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A125767 Least prime of the form n*T_i +/-1, where T is a triangular number.
 * @author Gregory Morse
 */
public class A125767 extends LambdaSequence {

  /** Construct the sequence. */
  public A125767() {
    super(1, n -> {
      long k = 0;
      while (true) {
        final Z t = Functions.TRIANGULAR.z(++k).multiply(n);
        if (t.subtract(1).isProbablePrime()) {
          return t.subtract(1);
        }
        if (t.add(1).isProbablePrime()) {
          return t.add(1);
        }
      }
    });
  }
}
