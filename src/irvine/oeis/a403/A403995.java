package irvine.oeis.a403;

import irvine.oeis.Combiner;
import irvine.oeis.a023.A023890;
import irvine.oeis.a101.A101203;

/**
 * A403995 Sum of the nonprimes &lt; n not dividing n.
 * @author Sean A. Irvine
 */
public class A403995 extends Combiner {

  /** Construct the sequence. */
  public A403995() {
    super(1, new A101203().skip(), new A023890(), SUBTRACT);
  }
}
