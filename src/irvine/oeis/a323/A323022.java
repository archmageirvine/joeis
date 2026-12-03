package irvine.oeis.a323;

import irvine.oeis.DirectSequence;
import irvine.oeis.a071.A071625;
import irvine.oeis.a181.A181819;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A323022 Fourth omega of n. Number of distinct multiplicities in the prime signature of n.
 * @author Gregory Morse
 */
public class A323022 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A323022() {
    super(1, DirectSequence.create(new A071625()), new A181819());
  }
}
