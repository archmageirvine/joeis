package irvine.oeis.a316;

import irvine.oeis.Combiner;
import irvine.oeis.a344.A344616;
import irvine.oeis.a344.A344617;

/**
 * A316524 Signed sum over the prime indices of n.
 * @author Gregory Morse
 */
public class A316524 extends Combiner {

  /** Construct the sequence. */
  public A316524() {
    super(1, new A344616(), new A344617(), MULTIPLY);
  }
}
