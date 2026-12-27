package irvine.oeis.a205;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A205172 Primes p == 5 (mod 8) such that p + 2 is also prime.
 * @author Gregory Morse
 */
public class A205172 extends FilterSequence {

  /** Construct the sequence. */
  public A205172() {
    super(1, new A000040(), n -> n.mod(Z.EIGHT).equals(Z.FIVE) && n.add(2).isProbablePrime());
  }
}
