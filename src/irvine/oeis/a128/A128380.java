package irvine.oeis.a128;

import irvine.math.z.Binomial;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000594;

/**
 * A128380 A097806^24 * A000594.
 * @author Gregory Morse
 */
public class A128380 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A128380() {
    super(1, new A000594(), new LambdaSequence(0, k -> Binomial.binomial(24, k)));
  }
}
