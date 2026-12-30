package irvine.oeis.a334;

import irvine.oeis.RecordSequence;
import irvine.oeis.a217.A217287;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A334468 List of distinct values of n + A217287(n).
 * @author Gregory Morse
 */
public class A334468 extends RecordSequence {

  /** Construct the sequence. */
  public A334468() {
    super(1, new SimpleTransformSequence(1, new A217287(), (n, k) -> k.add(n)));
  }
}
