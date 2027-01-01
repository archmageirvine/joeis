package irvine.oeis.a396;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A396852 Numbers k such that bigomega(k) &gt; omega(k)^2.
 * @author Gregory Morse
 */
public class A396852 extends FilterSequence {

  /** Construct the sequence. */
  public A396852() {
    super(1, new A000027(), n -> Functions.BIG_OMEGA.z(n).compareTo(Functions.OMEGA.z(n).square()) > 0);
  }
}
