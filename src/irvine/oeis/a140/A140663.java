package irvine.oeis.a140;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A140663 Decimal expansion of the number x defined by x^(x^x) = 27.
 * @author Gregory Morse
 */
public class A140663 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A140663() {
    super(1, CR.TWO, CR.THREE,
      x -> x.pow(x.pow(x)).subtract(27));
  }
}
