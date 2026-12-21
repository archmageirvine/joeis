package irvine.oeis.a296;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A296930 Inert rational primes in the field Q(sqrt(-17)).
 * @author Gregory Morse
 */
public class A296930 extends FilterSequence {

  /** Construct the sequence. */
  public A296930() {
    super(1, new A000040(), n -> Functions.KRONECKER.z(Z.valueOf(-17), n).equals(Z.valueOf(-1)));
  }
}
