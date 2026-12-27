package irvine.oeis.a219;

import irvine.oeis.a226.A226061;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A219665 One more than the partial sums of A219661.
 * @author Gregory Morse
 */
public class A219665 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A219665() {
    super(1, new A226061(), v -> v.add(1));
  }
}
