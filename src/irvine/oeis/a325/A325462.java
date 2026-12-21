package irvine.oeis.a325;

import irvine.oeis.GreedyImageExclusion;

/**
 * A325462 a(n) is the least number not 2*a(m) or 3*a(m)-1 for any m &lt; n.
 * @author Gregory Morse
 */
public class A325462 extends GreedyImageExclusion {

  /** Construct the sequence. */
  public A325462() {
    super(1, n -> n.multiply2(), n -> n.multiply(3).subtract(1));
  }
}
