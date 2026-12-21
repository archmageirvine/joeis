package irvine.oeis.a246;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A246765 Decimal expansion of a limit associated with the asymptotic number of ways of writing a number as a sum of powers of 2, with each power used at most twice (cardinality of "alternating bit sets" of a given number, also known as Stern's diatomic sequence).
 * @author Gregory Morse
 */
public class A246765 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A246765() {
    super(0, CR.THREE.pow(ComputableReals.SINGLETON.asinh(CR.HALF).divide(CR.LOG2)).divide(CR.FIVE.sqrt()));
  }
}
