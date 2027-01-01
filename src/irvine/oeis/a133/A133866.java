package irvine.oeis.a133;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A133866 Decimal expansion of the smallest positive fixed point of csc(x) (and csc^-1(x)).
 * @author Gregory Morse
 */
public class A133866 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A133866() {
    super(1, CR.ONE, CR.valueOf(1.5),
      x -> x.multiply(x.sin()).subtract(1));
  }
}
