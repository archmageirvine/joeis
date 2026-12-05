package irvine.oeis.a087;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A087654 Decimal expansion of D(1) where D(x) is the Dawson function.
 * @author Sean A. Irvine
 */
public class A087654 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A087654() {
    super(0, ComputableReals.SINGLETON.hypergeometric(CR.ONE, CR.valueOf(new Q(3, 2)), CR.NEG_ONE));
  }
}

