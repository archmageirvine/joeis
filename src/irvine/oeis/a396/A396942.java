package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396942 Decimal expansion of the probability that an acute triangle is formed by selecting two points independently and uniformly at random in a disk, and a third point uniformly at random on the segment of the radius between the second point and the circumference.
 * @author Gregory Morse
 */
public class A396942 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396942() {
    super(0, new A006752().getCR().multiply(2).divide(CR.PI)
      .add(CR.LOG2.divide(2))
      .subtract(CR.valueOf(11).divide(CR.PI.multiply(9)))
      .subtract(CR.FOUR.divide(9)));
  }
}
