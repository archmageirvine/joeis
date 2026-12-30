package irvine.oeis.a402;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A402595 a(n) = 1 if phi(d) obtains distinct values for all divisors d of n, otherwise 0, where phi is the Euler totient function, A000010.
 * @author Gregory Morse
 */
public class A402595 extends LambdaSequence {

  /** Construct the sequence. */
  public A402595() {
    super(1, n -> {
      final Set<Z> seen = new HashSet<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!seen.add(Functions.PHI.z(d))) {
          return Z.ZERO;
        }
      }
      return Z.ONE;
    });
  }
}
