package irvine.oeis.a403;

import irvine.oeis.Combiner;
import irvine.oeis.a319.A319410;

/**
 * A403033 allocated for Paolo Xausa.
 * @author Sean A. Irvine
 */
public class A403033 extends Combiner {

  /** Construct the sequence. */
  public A403033() {
    super(2, new A403031(), new A319410().skip(), SUBTRACT);
  }
}
