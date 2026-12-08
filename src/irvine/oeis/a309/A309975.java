package irvine.oeis.a309;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A309975 Digits of the 5-adic integer exp(-5).
 * @author Gregory Morse
 */
public class A309975 extends LambdaSequence {

  /** Construct the sequence. */
  public A309975() {
    super(0, PAdicSeries.exp(5, -5).digits(0));
  }
}
