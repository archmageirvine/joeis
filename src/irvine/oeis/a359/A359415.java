package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A359415 Numbers k such that phi(k) is a 5-smooth number where phi is the Euler totient function.
 * @author Gregory Morse
 */
public class A359415 extends FilterSequence {

  /** Construct the sequence. */
  public A359415() {
    super(1, new A000027(), k -> k.compareTo(Z.TWO) <= 0 || Functions.GPF.z(Functions.PHI.z(k)).compareTo(Z.FIVE) <= 0);
  }
}
