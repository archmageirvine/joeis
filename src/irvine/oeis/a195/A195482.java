package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195482 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the 2,sqrt(5),3 right triangle ABC.
 * @author Gregory Morse
 */
public class A195482 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195482() {
    super(0, CR.valueOf(4), CR.valueOf(5), Measure.NORMALIZED);
  }
}
