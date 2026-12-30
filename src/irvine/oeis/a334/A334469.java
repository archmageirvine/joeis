package irvine.oeis.a334;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a217.A217287;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A334469 Indices of zero or positive first differences in A217287.
 * @author Gregory Morse
 */
public class A334469 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A334469() {
    super(1, 1, new SimpleTransformSequence(1, new A217287(), (n, k) -> k.add(n)));
  }
}
