package irvine.oeis.a133;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A133917 Decimal expansion of the larger of the two real fixed points of the sinhc function.
 * @author Gregory Morse
 */
public class A133917 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A133917() {
    super(1, CR.valueOf(2.5), CR.THREE,
      x -> x.sinh().subtract(x.square()));
  }
}
