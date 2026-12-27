package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A236514 Primes with a binary weight greater than or equal to the binary weight of their squares.
 * @author Gregory Morse
 */
public class A236514 extends FilterSequence {

  /** Construct the sequence. */
  public A236514() {
    super(1, new A000040(), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count())
        .compareTo(Z.valueOf(n.square().toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count())) >= 0);
  }
}
