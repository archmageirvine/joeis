package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A344636 Numbers k such that half the numbers from 0 to k inclusive contain the digit "1".
 * @author Georg Fischer, Gregory Morse
 */
public class A344636 extends FiniteSequence {

  /** Construct the sequence. */
  public A344636() {
    super(1, FINITE, new Z[0]);
    A344474.halfNumbers(1).forEach(this::add);
  }
}
