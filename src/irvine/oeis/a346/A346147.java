package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A346147 Primes p such that p*p' mod (p+p') and floor(p*p'/(p+p')) are prime, where p' is the next prime after p.
 * @author Gregory Morse
 */
public class A346147 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A346147() {
    super(1, p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      final Z[] t = p.multiply(q).divideAndRemainder(p.add(q));
      return t[0].isProbablePrime() && t[1].isProbablePrime();
    });
  }
}
