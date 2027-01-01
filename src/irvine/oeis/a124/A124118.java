package irvine.oeis.a124;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A124118 Decimal expansion of Sum_{i&gt;=0} A004018(i)/2^i.
 * @author Gregory Morse
 */
public class A124118 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A124118() {
    super(1, RapidRealSum.sum(1, true, k -> CR.ONE.shiftRight(k * k)).multiply(2).add(1).square());
  }
}
