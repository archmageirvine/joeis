package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A178150 Primes p with digital sum dividing p+1.
 * @author Gregory Morse
 */
public class A178150 extends FilterSequence {

  /** Construct the sequence. */
  public A178150() {
    super(1, new A000040(), n -> n.add(1).mod(Functions.DIGIT_SUM.z(10, n)).equals(Z.valueOf(0)));
  }
}
