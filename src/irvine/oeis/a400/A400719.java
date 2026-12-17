package irvine.oeis.a400;

import irvine.oeis.Combiner;
import irvine.oeis.a010.A010846;

/**
 * A400719 a(n) = A010846(n) - A400536(n).
 * @author Sean A. Irvine
 */
public class A400719 extends Combiner {

  /** Construct the sequence. */
  public A400719() {
    super(1, new A010846(), new A400536(), SUBTRACT);
  }
}
