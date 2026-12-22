package irvine.oeis.a205;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A205171 The lesser of twin primes == 1 (mod 8).
 * @author Gregory Morse
 */
public class A205171 extends FilterSequence {

  /** Construct the sequence. */
  public A205171() {
    super(1, new A000040(), n -> n.mod(Z.valueOf(8)).equals(Z.valueOf(1)) && n.add(2).isProbablePrime());
  }
}
