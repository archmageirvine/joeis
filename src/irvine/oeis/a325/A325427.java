package irvine.oeis.a325;

import irvine.oeis.GreedyImageExclusion;

/**
 * A325427 a(n) is the least number not 2*a(m)+1 or floor(3*a(m)/2) for any m &lt; n.
 * @author Gregory Morse
 */
public class A325427 extends GreedyImageExclusion {

  /** Construct the sequence. */
  public A325427() {
    super(1, n -> n.multiply2().add(1), n -> n.multiply(3).divide2());
  }
}
