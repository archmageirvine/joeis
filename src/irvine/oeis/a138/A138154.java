package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A138154 Numbers k such that sigma(sigma(k))-phi(phi(k)) = 2k.
 * @author Georg Fischer
 */
public class A138154 extends FilterSequence {

  /** Construct the sequence. */
  public A138154() {
    super(1, new A000027(), n -> Functions.SIGMA1.z(Functions.SIGMA1.z(n)).subtract(Functions.PHI.z(Functions.PHI.z(n))).equals(n.multiply2()));
  }
}
