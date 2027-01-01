package irvine.oeis.a120;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A120811 Positive integers n such that n+d+1 is prime for all proper divisors d of n. Generalization of twin prime to all integers.
 * @author Gregory Morse
 */
public class A120811 extends FilterSequence {

  /** Construct the sequence. */
  public A120811() {
    super(1, new A000027(), n -> {
      if (n.equals(Z.ONE)) {
        return false;
      }
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!d.equals(n) && !n.add(d).add(1).isProbablePrime()) {
          return false;
        }
      }
      return true;
    });
  }
}
