package irvine.oeis.a404;

import irvine.oeis.Combiner;
import irvine.oeis.a023.A023890;
import irvine.oeis.a402.A402700;

/**
 * A404053 allocated for Wesley Ivan Hurt.
 * @author Sean A. Irvine
 */
public class A404053 extends Combiner {

  /** Construct the sequence. */
  public A404053() {
    super(1, new A023890(), new A402700(), ADD);
  }
}
