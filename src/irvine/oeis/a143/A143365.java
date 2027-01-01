package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A143365 Numbers k such that (prime(k)-11)/10 is a prime.
 * @author Gregory Morse
 */
public class A143365 extends FilterSequence {

  /** Construct the sequence. */
  public A143365() {
    super(1, new A000027(), k -> {
      final Z p = Functions.PRIME.z(k);
      return p.compareTo(Z.valueOf(11)) > 0 && p.mod(10) == 1 && p.subtract(11).divide(10).isProbablePrime();
    });
  }
}
