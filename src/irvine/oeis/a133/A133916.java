package irvine.oeis.a133;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A133916 Decimal expansion of the smaller of the two real fixed points of the sinhc function.
 * @author Gregory Morse
 */
public class A133916 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A133916() {
    super(1, CR.ONE, CR.valueOf(1.5),
      x -> x.sinh().subtract(x.square()));
  }
}
