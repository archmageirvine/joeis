package irvine.oeis.a219;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.triangle.RestrictedPartTriangle;

/**
 * A219181 Number of partitions of n into the maximal possible number of distinct prime parts or 0 if there are no such partitions.
 * @author Gregory Morse
 */
public class A219181 extends RestrictedPartTriangle {

  /** Construct the sequence. */
  public A219181() {
    super(Predicates.PRIME::is, true, false);
  }

  private int mN = -1;

  protected Z select(final Z previous, final Z current) {
    return current;
  }

  @Override
  public Z next() {
    final int last = maxParts(++mN);
    Z result = super.next();
    for (int k = 1; k <= last; ++k) {
      result = select(result, super.next());
    }
    return result;
  }
}
