package irvine.oeis.a133;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A133868 Decimal expansion of the smallest positive fixed point of sec(x).
 * @author Gregory Morse
 */
public class A133868 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A133868() {
    super(1, CR.valueOf(4.75), CR.FIVE,
      x -> x.multiply(x.cos()).subtract(1));
  }
}
