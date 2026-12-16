package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195424 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the 5,12,13 right triangle ABC.
 * @author Gregory Morse
 */
public class A195424 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195424() {
    super(0, CR.valueOf(25), CR.valueOf(144), Measure.NORMALIZED);
  }
}
