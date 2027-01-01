package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A226384 Numbers k such that rad(phi(k)) = phi(rad(k)).
 * @author Gregory Morse
 */
public class A226384 extends FilterSequence {

  /** Construct the sequence. */
  public A226384() {
    super(1, new A000027(), n -> Functions.RAD.z(Functions.PHI.z(n)).equals(Functions.PHI.z(Functions.RAD.z(n))));
  }
}
