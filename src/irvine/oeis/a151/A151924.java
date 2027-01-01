package irvine.oeis.a151;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A151924 Decimal expansion of first local maximum of x^2*sin(x).
 * @author Gregory Morse
 */
public class A151924 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A151924() {
    super(1, CR.TWO, CR.THREE,
      x -> x.tan().multiply(2).add(x));
  }
}
