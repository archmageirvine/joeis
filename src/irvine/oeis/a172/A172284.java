package irvine.oeis.a172;

import irvine.math.cr.functions.BesselZero;
import irvine.oeis.LambdaSequence;

/**
 * A172284 First positive zeros of Bessel function of order n rounded to nearest integer.
 * @author Gregory Morse
 */
public class A172284 extends LambdaSequence {

  /** Construct the sequence. */
  public A172284() {
    super(1, n -> new BesselZero(Math.toIntExact(n) - 1, false).nearest());
  }
}
