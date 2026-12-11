package irvine.oeis.a340;

import irvine.math.partition.FactorizationProfile;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A340854 Numbers that cannot be factored into factors &gt; 1, the least of which is odd.
 * @author Gregory Morse
 */
public class A340854 extends FilterSequence {

  /** Construct the sequence. */
  public A340854() {
    super(1, new A000027(), n -> !FactorizationProfile.hasOddLeastFactor(n));
  }
}
