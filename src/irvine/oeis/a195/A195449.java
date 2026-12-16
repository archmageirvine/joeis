package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195449 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the 1,3,sqrt(10) right triangle ABC.
 * @author Gregory Morse
 */
public class A195449 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195449() {
    super(0, CR.valueOf(1), CR.valueOf(9), Measure.NORMALIZED);
  }
}
