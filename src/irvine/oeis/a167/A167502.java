package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A167502 Sequence A167500 (= list of nonzero bits in this sequence), written in binary.
 * @author Gregory Morse
 */
public class A167502 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A167502() {
    super(1, new A167500(), k -> new Z(k.toString(2)));
  }
}
