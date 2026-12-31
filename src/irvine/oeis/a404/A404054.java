package irvine.oeis.a404;

import irvine.oeis.Combiner;
import irvine.oeis.a033.A033273;

/**
 * A404054 allocated for Wesley Ivan Hurt.
 * @author Sean A. Irvine
 */
public class A404054 extends Combiner {

  /** Construct the sequence. */
  public A404054() {
    super(1, new A404056(), new A033273(), SUBTRACT);
  }
}
