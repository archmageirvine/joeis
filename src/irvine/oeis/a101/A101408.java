package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A101408 Primes p such that p+1000 or p-1000 are also primes.
 * @author Gregory Morse
 */
public class A101408 extends FilterSequence {

  /** Construct the sequence. */
  public A101408() {
    super(1, new A000040(), n ->
      ((n.compareTo(Z.valueOf(1000)) > 0) && n.subtract(1000).isProbablePrime()) || n
        .add(1000).isProbablePrime());
  }
}
