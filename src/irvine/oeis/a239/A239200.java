package irvine.oeis.a239;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A239200 Expansion of Pi in the irrational base b=log(7).
 * @author Gregory Morse
 */
public class A239200 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A239200() {
    super(-1, CR.PI, CR.SEVEN.log(), 1);
  }
}
