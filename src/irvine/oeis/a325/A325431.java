package irvine.oeis.a325;

import irvine.oeis.GreedyImageExclusion;

/**
 * A325431 a(n) is the least number not 3*a(m) or 4*a(m) for any m &lt; n.
 * @author Gregory Morse
 */
public class A325431 extends GreedyImageExclusion {

  /** Construct the sequence. */
  public A325431() {
    super(1, n -> n.multiply(3), n -> n.multiply(4));
  }
}
