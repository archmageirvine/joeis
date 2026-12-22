package irvine.oeis.a296;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A296925 Inert rational primes in the field Q(sqrt(-10)).
 * @author Gregory Morse
 */
public class A296925 extends FilterSequence {

  /** Construct the sequence. */
  public A296925() {
    super(1, new A000040(), n -> Functions.KRONECKER.z(Z.valueOf(-10), n).equals(Z.valueOf(-1)));
  }
}
