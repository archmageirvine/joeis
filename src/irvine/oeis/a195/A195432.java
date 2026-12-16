package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.CentroidPhilo;

/**
 * A195432 Decimal expansion of normalized Philo sum, Philo(ABC,G), where G=centroid of the 8,15,17 right triangle ABC.
 * @author Gregory Morse
 */
public class A195432 extends CentroidPhilo {

  /** Construct the sequence. */
  public A195432() {
    super(0, CR.valueOf(64), CR.valueOf(225), Measure.NORMALIZED);
  }
}
