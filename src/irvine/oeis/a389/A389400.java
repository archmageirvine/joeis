package irvine.oeis.a389;

import irvine.math.cr.CR;
import irvine.oeis.a387.A387506;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A389400 Decimal expansion of Sum_{c composite} 1/c - log(1 + 1/c).
 * @author Gregory Morse
 */
public class A389400 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A389400() {
    super(0, CR.GAMMA.add(CR.LOG2).subtract(1).subtract(new A387506().getCR()));
  }
}
