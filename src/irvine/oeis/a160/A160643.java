package irvine.oeis.a160;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a161.A161921;

/**
 * A160643 Bisect A053445 then calculate the first differences of the resulting sequence.
 * @author Gregory Morse
 */
public class A160643 extends PrependSequence {

  /** Construct the sequence. */
  public A160643() {
    super(1, new DifferenceSequence(2, new A161921()), 0);
  }
}
