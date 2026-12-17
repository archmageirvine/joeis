package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013369 Expansion of e.g.f. exp(sin(x)-sinh(x)).
 * @author Sean A. Irvine
 */
public class A013369 extends EgfSequence {

  /** Construct the sequence. */
  public A013369() {
    super(0, "exp((sin(x)-sinh(x)))");
  }
}
