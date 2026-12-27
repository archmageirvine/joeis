package irvine.oeis.a216;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A216639 A027642(6*n+6)/(sequence of period 2:repeat 42,210).
 * @author Gregory Morse
 */
public class A216639 extends LambdaSequence {

  /** Construct the sequence. */
  public A216639() {
    super(0, n -> {
      // Von Staudt-Clausen: primes p with p - 1 dividing 6(n + 1).
      Z den = Z.ONE;
      for (final Z d : Jaguar.factor(6 * (n + 1)).divisors()) {
        final Z p = d.add(1);
        if (p.isProbablePrime()) {
          den = den.multiply(p);
        }
      }
      return den.divide((n & 1) == 0 ? 42 : 210);
    });
  }
}
