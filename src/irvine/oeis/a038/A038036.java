package irvine.oeis.a038;

import irvine.oeis.Combiner;
import irvine.oeis.a037.A037234;
import irvine.oeis.a037.A037290;

/**
 * A038036 Number of nonisomorphic and nonantiisomorphic rings with n elements.
 * @author Gregory Morse
 */
public class A038036 extends Combiner {

  /** Construct the sequence. */
  public A038036() {
    super(1, new A037234().skip(), new A037290(), AVERAGE);
  }
}
