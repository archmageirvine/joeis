package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195498 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the right triangle ABC having sidelengths (a,b,c)=(r-1,r,sqrt(3)), where r=(1+sqrt(5))/2 (the golden ratio).
 * @author Gregory Morse
 */
public class A195498 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195498() {
    super(0, CR.PHI.subtract(1).square(), CR.PHI.square(), Measure.NORMALIZED);
  }
}
