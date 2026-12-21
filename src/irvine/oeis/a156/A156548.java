package irvine.oeis.a156;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A156548 Decimal expansion of the real part of the limit of f(f(...f(0)...)) where f(z)=sqrt(i+z).
 * @author Gregory Morse
 */
public class A156548 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A156548() {
    super(1, CR.HALF.add(CR.ONE.add(CR.valueOf(17).sqrt()).divide(8).sqrt()));
  }
}
