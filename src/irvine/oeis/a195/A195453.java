package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195453 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the 2,3,sqrt(13) right triangle ABC.
 * @author Gregory Morse
 */
public class A195453 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195453() {
    super(0, CR.valueOf(4), CR.valueOf(9), Measure.NORMALIZED);
  }
}
