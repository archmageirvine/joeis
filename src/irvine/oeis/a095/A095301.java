package irvine.oeis.a095;

import irvine.oeis.DistinctSequence;
import irvine.oeis.a050.A050973;

/**
 * A095301 Numbers n such that there is some k &lt; n with n*sigma(k) = k*sigma(n).
 * @author Gregory Morse
 */
public class A095301 extends DistinctSequence {

  /** Construct the sequence. */
  public A095301() {
    super(1, new A050973());
  }
}
