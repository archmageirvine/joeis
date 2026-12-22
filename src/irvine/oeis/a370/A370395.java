package irvine.oeis.a370;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a014.A014574;
import irvine.oeis.a126.A126706;

/**
 * A370395 Numbers k that are neither squarefree nor prime powers sandwiched between twin primes.
 * @author Gregory Morse
 */
public class A370395 extends IntersectionSequence {

  /** Construct the sequence. */
  public A370395() {
    super(1, new A014574(), new A126706());
  }
}
