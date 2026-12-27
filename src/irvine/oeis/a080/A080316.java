package irvine.oeis.a080;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080316 a(n) = A080315(n) - 2^A000523(A080315(n)), i.e., the terms of A080315 without their most significant bit.
 * @author Gregory Morse
 */
public class A080316 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080316() {
    super(0, new A080315(), t -> t.clearBit(t.bitLength() - 1));
  }
}
