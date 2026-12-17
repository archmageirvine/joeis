package irvine.oeis.a139;

import irvine.math.z.Z;
import irvine.oeis.a000.A000668;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A139296 a(n) = 2^(2p - 1)/2, where p is the n-th Mersenne prime A000668(n).
 * @author Georg Fischer, Gregory Morse
 */
public class A139296 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A139296() {
    super(new A000668(), k -> Z.ONE.shiftLeft(k.subtract(1).multiply2().longValueExact()));
  }
}
