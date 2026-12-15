package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.q.Q;

/**
 * Philo lengths through the centroid of a right triangle and their normalized sum.
 * Following the program in A195304, BC = a, AB = b, and AC is the hypotenuse.
 * Lengths refer to the rays forming each angle.
 * @author Gregory Morse
 */
public class CentroidPhilo extends DecimalExpansionSequence {

  /** Quantity to expand. */
  public enum Measure {
    /** Length across angle A. */
    A,
    /** Length across the right angle at B. */
    B,
    /** Length across angle C. */
    C,
    /** Sum of lengths divided by the perimeter. */
    NORMALIZED
  }

  private static final Q THIRD = new Q(1, 3);

  private static CR acute(final CR a2, final CR b2) {
    // The intercepts on rays AB and AC, in units of the corresponding
    // side lengths, are (1+t)/3 and (1+1/t)/3 for t positive.
    // The derivative of the squared length changes sign at the unique
    // root of (t-1)(t^2+1) = a^2/b^2. Solve the depressed cubic.
    final CR u = a2.divide(b2).multiply(27).add(20);
    final CR v = u.add(u.square().add(32).sqrt()).divide(54).pow(THIRD);
    final CR t = v.add(THIRD).subtract(v.inverse().multiply(2).divide(9));
    return t.subtract(1).square().multiply(b2).add(a2).sqrt().multiply(t.inverse().add(1)).divide(3);
  }

  private static CR right(final CR a2, final CR b2) {
    return a2.pow(THIRD).add(b2.pow(THIRD)).pow(new Q(3, 2)).divide(3);
  }

  private static CR length(final CR a2, final CR b2, final Measure measure) {
    switch (measure) {
      case A:
        return acute(a2, b2);
      case C:
        return acute(b2, a2);
      case B:
        return right(a2, b2);
      default:
        return acute(a2, b2).add(acute(b2, a2)).add(right(a2, b2))
          .divide(a2.sqrt().add(b2.sqrt()).add(a2.add(b2).sqrt()));
    }
  }

  /**
   * Construct the sequence.
   * @param offset decimal offset
   * @param a2 squared length of BC
   * @param b2 squared length of AC
   * @param measure quantity to expand
   */
  protected CentroidPhilo(final int offset, final CR a2, final CR b2, final Measure measure) {
    super(offset, length(a2, b2, measure));
  }
}
