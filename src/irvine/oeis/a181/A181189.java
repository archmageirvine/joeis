package irvine.oeis.a181;

import irvine.math.group.AbelianOrderSamples;
import irvine.oeis.LambdaSequence;

/**
 * A181189 Maximal number of elements needed to identify an abelian group of order n by testing the order of random elements.
 * @author Gregory Morse
 */
public class A181189 extends LambdaSequence {

  /** Construct the sequence. */
  public A181189() {
    super(1, n -> AbelianOrderSamples.guaranteed(Math.toIntExact(n)));
  }
}
