package irvine.oeis.a362;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a229.A229037;

/**
 * A362942 Partial sums of A229037.
 * @author Gregory Morse
 */
public class A362942 extends PartialSumSequence {

  /** Construct the sequence. */
  public A362942() {
    super(1, new A229037());
  }
}
