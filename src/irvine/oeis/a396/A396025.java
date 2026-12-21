package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A396025 Decimal expansion of the probability that Buffon's needle will not land on any line when dropped on a hexagonal tiling in which the inradius of each hexagon equals the length of the needle.
 * @author Gregory Morse
 */
public class A396025 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A396025() {
    super(0, CR.valueOf(11).divide(12).subtract(CR.EIGHT.subtract(CR.THREE.sqrt()).divide(CR.PI.multiply(4))));
  }
}
