package irvine.oeis.a181;

import irvine.math.group.AbelianOrderSamples;
import irvine.oeis.LambdaSequence;

/**
 * A181566 Minimum number of random elements such that their orders allow identification of an abelian group of order n (sampled uniformly) with probability greater than 1/2.
 * @author Gregory Morse
 */
public class A181566 extends LambdaSequence {

  /** Construct the sequence. */
  public A181566() {
    super(1, n -> AbelianOrderSamples.moreThanHalf(Math.toIntExact(n)));
  }
}
