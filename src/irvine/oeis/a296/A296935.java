package irvine.oeis.a296;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A296935 Rational primes that decompose in the field Q(sqrt(11)).
 * @author Gregory Morse
 */
public class A296935 extends FilterSequence {

  /** Construct the sequence. */
  public A296935() {
    super(1, new A000040(), n -> Functions.KRONECKER.z(Z.valueOf(11), n).equals(Z.valueOf(1)));
  }
}
