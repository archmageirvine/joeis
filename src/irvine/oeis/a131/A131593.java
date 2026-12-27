package irvine.oeis.a131;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a003.A003684;

/**
 * A131593 Number of norep emirps less than 10^n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A131593 extends FiniteSequence {

  /** Construct the sequence. */
  public A131593() {
    super(1, FINITE, new Z[0]);
    Z sum = Z.ZERO;
    for (final Z count : new A003684().getInitTerms()) {
      sum = sum.add(count);
      add(sum);
    }
  }
}
