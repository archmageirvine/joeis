package irvine.oeis.a213;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A213727 a(n) = 0 if n is in the infinite trunk of the "binary beanstalk", otherwise number of nodes (including leaves and the node n itself) in that finite branch of the beanstalk.
 * @author Gregory Morse
 */
public class A213727 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A213727() {
    super(0, new A213726(), k -> k.isZero() ? k : k.multiply2().subtract(1));
  }
}
