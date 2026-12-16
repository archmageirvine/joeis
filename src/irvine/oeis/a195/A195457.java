package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195457 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the sqrt(2),sqrt(3),sqrt(5) right triangle ABC.
 * @author Gregory Morse
 */
public class A195457 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195457() {
    super(0, CR.valueOf(2), CR.valueOf(3), Measure.NORMALIZED);
  }
}
