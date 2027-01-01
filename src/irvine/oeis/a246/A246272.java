package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a336.A336835;

/**
 * A246272 Starting from n, the number of iterations of A003961 needed before the result has only prime factors of the form 4k+1 (a(1) = 0). [Where A003961(n) shifts the prime factorization of n one step towards larger primes].
 * @author Gregory Morse
 */
public class A246272 extends A336835 {

  /** Construct the sequence. */
  public A246272() {
    super(new A000027(), fs -> {
      for (final Z p : fs.toZArray()) {
        if (p.mod(4) != 1) {
          return false;
        }
      }
      return true;
    });
  }
}
