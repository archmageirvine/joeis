package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a357.A357963;

/**
 * A358267 a(1) = 1, a(2) = 2. Thereafter:(i). If no prime divisor of a(n-1) divides a(n-2), a(n) is the least novel multiple of the squarefree kernel of a(n-1). (ii). If some (but not all) prime divisors of a(n-1) do not divide a(n-2), a(n) is the least of the least novel multiples of all such primes. (iii). If every prime divisor of a(n-1) also divides a(n-2), a(n) = u, the least unused number.
 * @author Gregory Morse
 */
public class A358267 extends A357963 {

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Z r = Functions.RAD.z(j);
    if (i.gcd(j).isOne()) {
      return multiple(r);
    }
    return i.mod(r).isZero() ? multiple(Z.ONE) : choose(j, i);
  }
}
