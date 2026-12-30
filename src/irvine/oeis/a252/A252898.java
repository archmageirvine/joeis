package irvine.oeis.a252;

import irvine.math.cr.CR;
import irvine.math.cr.StieltjesGamma;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A252898 Decimal expansion of 1 + gamma_1, where gamma_1 is the first Stieltjes constant.
 * @author Gregory Morse
 */
public class A252898 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A252898() {
    super(0, CR.ONE.add(new StieltjesGamma(1)));
  }
}
