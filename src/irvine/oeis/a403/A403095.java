package irvine.oeis.a403;

import irvine.oeis.EngelExpansionSequence;
import irvine.oeis.a033.A033308;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403095 Engel expansion of the Copeland-Erd\u0151s constant.
 * @author Sean A. Irvine
 */
public class A403095 extends EngelExpansionSequence {

  /** Construct the sequence. */
  public A403095() {
    super(DecimalExpansionSequence.create(new A033308()).getCR());
  }
}
