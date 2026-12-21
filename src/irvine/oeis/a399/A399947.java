package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399947 Decimal expansion of 31*Pi/6 - sqrt(3).
 * @author Gregory Morse
 */
public class A399947 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399947() {
    super(2, CR.PI.multiply(31).divide(6).subtract(CR.THREE.sqrt()));
  }
}
