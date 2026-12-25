package irvine.oeis.a381;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A381036 a(n) = 1 if there is a digit &gt; 1 in the primorial base expansion of n, and the corresponding radix primes of all such digits are also prime factors of n, otherwise 0.
 * @author Gregory Morse
 */
public class A381036 extends LambdaSequence {

  /** Construct the sequence. */
  public A381036() {
    super(0, n -> matches(Z.valueOf(n)) ? Z.ONE : Z.ZERO);
  }

  static boolean matches(final Z n) {
    final List<Z> d = PrimorialDigits.digits(n);
    boolean found = false;
    for (int k = 0; k < d.size(); ++k) {
      if (d.get(k).compareTo(Z.ONE) > 0) {
        if (n.mod(Functions.PRIME.l(d.size() - k)) != 0) {
          return false;
        }
        found = true;
      }
    }
    return found;
  }
}
