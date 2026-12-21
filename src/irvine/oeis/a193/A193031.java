package irvine.oeis.a193;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A193031 Decimal expansion of the constant term of the reduction of 2^x by x^2-&gt;x+1.
 * @author Gregory Morse
 */
public class A193031 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A193031() {
    super(1, CR.ONE.add(CR.THREE.add(CR.FOUR.pow(CR.PHI)).divide(CR.FIVE.sqrt())).divide(CR.PHI.multiply(CR.TWO.pow(CR.PHI))));
  }
}
