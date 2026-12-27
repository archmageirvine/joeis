package irvine.oeis.a034;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a139.A139826;

/**
 * A034168 Disjoint discriminants (one form per genus) of type 2 (doubled).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A034168 extends FiniteSequence {

  /** Construct the sequence. */
  public A034168() {
    super(1, FINITE, new Z[0]);
    for (final Z n : new A139826().getInitTerms()) {
      if (n.isEven()) {
        add(n);
      }
    }
  }
}
