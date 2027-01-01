package irvine.oeis.a403;

import irvine.oeis.InverseSequence;
import irvine.oeis.a402.A402740;

/**
 * A403393 Smallest number k such that A402740(k) = n.
 * @author Sean A. Irvine
 */
public class A403393 extends InverseSequence {

  /** Construct the sequence. */
  public A403393() {
    super(1, new A402740());
  }
}

