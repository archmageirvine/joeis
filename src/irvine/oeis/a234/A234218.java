package irvine.oeis.a234;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A234218 Primes whose cubes are odious.
 * @author Gregory Morse
 */
public class A234218 extends FilterSequence {

  /** Construct the sequence. */
  public A234218() {
    super(1, new A000040(), n ->
      Z.valueOf(n.pow(3).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).isOdd());
  }
}
