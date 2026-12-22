package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A225222 Primes with more than twice as many 1's as 0's in binary.
 * @author Gregory Morse
 */
public class A225222 extends FilterSequence {

  /** Construct the sequence. */
  public A225222() {
    super(1, new A000040(), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count())
        .compareTo(Z.valueOf(2)
        .multiply(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count())) > 0);
  }
}
