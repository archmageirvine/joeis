package irvine.oeis.a309;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A309988 Digits of the 7-adic integer exp(-7).
 * @author Gregory Morse
 */
public class A309988 extends LambdaSequence {

  /** Construct the sequence. */
  public A309988() {
    super(0, PAdicSeries.exp(7, -7).digits(0));
  }
}
