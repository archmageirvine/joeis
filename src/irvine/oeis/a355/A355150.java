package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.a354.A354169;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A355150 The Hamming weight of A354169, a(n) = A000120(A354169(n)).
 * @author Gregory Morse
 */
public class A355150 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A355150() {
    super(0, new A354169(), n -> Z.valueOf(n.bitCount()));
  }
}
