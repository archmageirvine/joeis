package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195411 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the 3,4,5 right triangle ABC.
 * @author Gregory Morse
 */
public class A195411 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195411() {
    super(0, CR.valueOf(9), CR.valueOf(16), Measure.NORMALIZED);
  }
}
