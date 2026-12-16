package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195474 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the 1,sqrt(2),sqrt(3) right triangle ABC.
 * @author Gregory Morse
 */
public class A195474 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195474() {
    super(0, CR.valueOf(1), CR.valueOf(2), Measure.NORMALIZED);
  }
}
