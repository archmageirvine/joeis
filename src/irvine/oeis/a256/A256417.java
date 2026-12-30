package irvine.oeis.a256;

import irvine.oeis.a064.A064413;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256417 The EKG sequence (A064413) smoothed by replacing each prime p with 2p and each thrice-prime 3p also with 2p.
 * @author Gregory Morse
 */
public class A256417 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256417() {
    super(1, new A064413(), A256415::smooth);
  }
}
