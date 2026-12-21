package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396026 Decimal expansion of the probability that Buffon's needle will land on exactly one line when dropped on a hexagonal tiling in which the inradius of each hexagon equals the length of the needle.
 * @author Gregory Morse
 */
public class A396026 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396026() {
    super(0, CR.ONE.divide(6).add(CR.FOUR.subtract(CR.THREE.sqrt()).divide(CR.PI.multiply(2))));
  }
}
