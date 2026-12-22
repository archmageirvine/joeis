package irvine.oeis.a297;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A297175 Rational primes that decompose in the field Q(sqrt(19)).
 * @author Gregory Morse
 */
public class A297175 extends FilterSequence {

  /** Construct the sequence. */
  public A297175() {
    super(1, new A000040().skip(1), n -> Functions.KRONECKER.z(Z.valueOf(19), n).equals(Z.valueOf(1)));
  }
}
