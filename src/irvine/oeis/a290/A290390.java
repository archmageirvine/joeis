package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.a002.A002275;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A290390 Double repunit numbers: repunits with repunit indices.
 * @author Georg Fischer, Gregory Morse
 */
public class A290390 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A290390() {
    super(new A002275(), k -> Z.TEN.pow(k).subtract(1).divide(9));
  }
}
