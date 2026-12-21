package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197588 Decimal expansion of the maximum of (cos(x))^2+(sin(3x))^2.
 * @author Gregory Morse
 */
public class A197588 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197588() {
    super(1, CR.ONE.add(CR.FOUR.divide(CR.THREE.sqrt().multiply(3))));
  }
}
