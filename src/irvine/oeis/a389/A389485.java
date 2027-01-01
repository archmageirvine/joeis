package irvine.oeis.a389;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A389485 Decimal expansion of the least x &gt; 0 such that exp(x) - tan(x) = 0.
 * @author Gregory Morse
 */
public class A389485 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A389485() {
    super(1, CR.valueOf(1.25), CR.valueOf(1.5),
      x -> x.tan().subtract(x.exp()));
  }
}
