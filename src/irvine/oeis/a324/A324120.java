package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324120 Binary weight of SumXOR variant of A297168: a(n) = A000120(A324180(n)).
 * @author Gregory Morse
 */
public class A324120 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324120() {
    super(1, new A324180(), k -> Z.valueOf(k.bitCount()));
  }
}
