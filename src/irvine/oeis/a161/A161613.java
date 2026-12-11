package irvine.oeis.a161;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A161613 Primes p such that 2p+3*5*7*11*13*17*19*23*29*31*37 is prime.
 * @author Gregory Morse
 */
public class A161613 extends FilterSequence {

  /** Construct the sequence. */
  public A161613() {
    super(1, new A000040(), k -> k.multiply(2).add(Z.valueOf(5).multiply(3).multiply(7).multiply(11).multiply(13).multiply(17).multiply(19).multiply(23).multiply(29).multiply(31).multiply(37)).isPrime());
  }
}
