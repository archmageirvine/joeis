package irvine.oeis.a389;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A389484 Decimal expansion of the least x &gt; 0 such that exp(-x) - tan(x) = 0.
 * @author Gregory Morse
 */
public class A389484 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A389484() {
    super(0, CR.ZERO, CR.ONE,
      x -> x.tan().subtract(x.negate().exp()));
  }
}
