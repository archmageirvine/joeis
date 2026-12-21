package irvine.oeis.a394;

import irvine.math.cr.CR;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394106 Decimal expansion of the probability that three points uniformly and independently selected at random from the interior of a cube form the vertices of an obtuse triangle.
 * @author Gregory Morse
 */
public class A394106 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394106() {
    super(0, CR.valueOf(323338).divide(385875)
      .subtract(new A006752().getCR().multiply(13).divide(35))
      .add(CR.PI.multiply(4859).divide(62720))
      .subtract(CR.PI.multiply(73).divide(CR.SQRT2.multiply(1680)))
      .subtract(CR.PI.square().divide(105))
      .add(CR.PI.multiply(3).multiply(CR.LOG2).divide(224))
      .subtract(CR.PI.multiply(3).multiply(CR.ONE
          .add(CR.SQRT2).log()).divide(224)));
  }
}
