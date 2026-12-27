package irvine.oeis.a034;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A034169 Disjoint discriminants (one form per genus) of type 2.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A034169 extends FiniteSequence {

  /** Construct the sequence. */
  public A034169() {
    super(1, FINITE, new Z[0]);
    for (final Z n : new A034168().getInitTerms()) {
      add(n.divide2());
    }
  }
}
