package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195490 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the sqrt(7),3,4 right triangle ABC.
 * @author Gregory Morse
 */
public class A195490 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195490() {
    super(0, CR.valueOf(7), CR.valueOf(9), Measure.NORMALIZED);
  }
}
