package irvine.oeis.a034;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a139.A139826;

/**
 * A034170 Disjoint discriminants (one form per genus) of type 1.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A034170 extends FiniteSequence {

  /** Construct the sequence. */
  public A034170() {
    super(1, FINITE, new Z[0]);
    for (final Z n : new A139826().getInitTerms()) {
      if (!Z.ONE.equals(n) && n.mod(4) == 1) {
        add(n);
      }
    }
  }
}
