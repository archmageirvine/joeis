package irvine.oeis.a325;

import irvine.oeis.GreedyImageExclusion;

/**
 * A325442 a(n) is the least number not 2*a(m)-1 or 3*a(m) for any m &lt; n.
 * @author Gregory Morse
 */
public class A325442 extends GreedyImageExclusion {

  /** Construct the sequence. */
  public A325442() {
    super(1, n -> n.multiply2().subtract(1), n -> n.multiply(3));
  }
}
