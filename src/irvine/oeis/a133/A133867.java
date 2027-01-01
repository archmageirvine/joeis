package irvine.oeis.a133;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A133867 Decimal expansion of the smallest positive fixed point of csch(x) (and csch^-1(x)).
 * @author Gregory Morse
 */
public class A133867 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A133867() {
    super(0, CR.ZERO, CR.ONE,
      x -> x.multiply(x.sinh()).subtract(1));
  }
}
