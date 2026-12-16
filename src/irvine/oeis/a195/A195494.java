package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195494 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the right triangle ABC having sidelengths (a,b,c)=(1,sqrt(r),r), where r=(1+sqrt(5))/2 (the golden ratio).
 * @author Gregory Morse
 */
public class A195494 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195494() {
    super(0, CR.ONE, CR.PHI, Measure.NORMALIZED);
  }
}
