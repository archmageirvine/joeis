package irvine.oeis.a321;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A321692 Digits of the 2-adic integer exp(-4).
 * @author Gregory Morse
 */
public class A321692 extends LambdaSequence {

  /** Construct the sequence. */
  public A321692() {
    super(0, PAdicSeries.exp(2, -4).digits(0));
  }
}
