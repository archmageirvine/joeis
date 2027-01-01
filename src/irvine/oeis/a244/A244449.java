package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A244449 Numbers n such that phi(phi(n))+sigma(sigma(n))=5n.
 * @author Gregory Morse
 */
public class A244449 extends FilterSequence {

  /** Construct the sequence. */
  public A244449() {
    super(1, new A000027(), k -> Functions.PHI.z(Functions.PHI.z(k)).add(Functions.SIGMA1.z(Functions.SIGMA1.z(k))).equals(k.multiply(5)));
  }
}
