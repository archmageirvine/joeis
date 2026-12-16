package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195478 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the 1,sqrt(3),2 right triangle ABC.
 * @author Gregory Morse
 */
public class A195478 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195478() {
    super(0, CR.valueOf(1), CR.valueOf(3), Measure.NORMALIZED);
  }
}
