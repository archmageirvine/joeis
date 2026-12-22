package irvine.oeis.a296;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A296926 Rational primes that decompose in the field Q(sqrt(-13)).
 * @author Gregory Morse
 */
public class A296926 extends FilterSequence {

  /** Construct the sequence. */
  public A296926() {
    super(1, new A000040(), n -> Functions.KRONECKER.z(Z.valueOf(-13), n).equals(Z.valueOf(1)));
  }
}
