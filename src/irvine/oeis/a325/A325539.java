package irvine.oeis.a325;

import irvine.oeis.GreedyImageExclusion;

/**
 * A325539 a(n) is the least number not 2*a(m)+1 or 3*a(m)+2 for any m &lt; n.
 * @author Gregory Morse
 */
public class A325539 extends GreedyImageExclusion {

  /** Construct the sequence. */
  public A325539() {
    super(1, n -> n.multiply2().add(1), n -> n.multiply(3).add(2));
  }
}
