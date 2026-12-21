package irvine.oeis.a156;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A156590 Decimal expansion of the imaginary part of the limit of f(f(...f(0)...)) where f(z)=sqrt(i+z).
 * @author Gregory Morse
 */
public class A156590 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A156590() {
    super(0, CR.valueOf(17).sqrt().subtract(1).divide(8).sqrt());
  }
}
