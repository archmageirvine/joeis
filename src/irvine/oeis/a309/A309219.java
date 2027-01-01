package irvine.oeis.a309;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309219 Number of distinct primes formed by concatenating two (not necessarily distinct) divisors of n.
 * @author Gregory Morse
 */
public class A309219 extends LambdaSequence {

  /** Construct the sequence. */
  public A309219() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      final HashSet<Z> primes = new HashSet<>();
      for (final Z x : d) {
        for (final Z y : d) {
          final Z v = new Z(x.toString() + y);
          if (v.isProbablePrime()) {
            primes.add(v);
          }
        }
      }
      return Z.valueOf(primes.size());
    });
  }
}
