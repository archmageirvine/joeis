package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A172216 Smallest k such that sum of digits of prime(n)^k is prime.
 * @author Gregory Morse
 */
public class A172216 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A172216() {
    super(1, new A000040(), p -> {
      Z t = p;
      long k = 1;
      while (!Functions.DIGIT_SUM.z(t).isProbablePrime()) {
        t = t.multiply(p);
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
