package irvine.oeis.a229;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a220.A220517;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A229946 Height of the peaks and the valleys in the Dyck path whose j-th ascending line segment has A141285(j) steps and whose j-th descending line segment has A194446(j) steps.
 * @author Gregory Morse
 */
public class A229946 extends PartialSumSequence {

  /** Construct the sequence. */
  public A229946() {
    super(0, new SimpleTransformSequence(1, new A220517(),
      (n, k) -> (n & 1) == 0 ? k.negate() : k).prepend(0));
  }
}
