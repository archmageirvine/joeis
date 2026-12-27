package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A344634 Numbers k such that half the numbers from 0 to k inclusive contain the digit "0".
 * @author Georg Fischer, Gregory Morse
 */
public class A344634 extends FiniteSequence {

  /** Construct the sequence. */
  public A344634() {
    super(1, FINITE, new Z[0]);
    A344474.halfNumbers(0).forEach(this::add);
  }
}
