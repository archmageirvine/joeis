package irvine.oeis.a401;

import irvine.oeis.Combiner;
import irvine.oeis.a404.A404060;
import irvine.oeis.a404.A404068;

/**
 * A401156 allocated for Wesley Ivan Hurt.
 * @author Sean A. Irvine
 */
public class A401156 extends Combiner {

  /** Construct the sequence. */
  public A401156() {
    super(1, new A404068(), new A404060(), SUBTRACT);
  }
}
