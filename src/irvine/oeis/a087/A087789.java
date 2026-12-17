package irvine.oeis.a087;

import irvine.oeis.PrependSequence;
import irvine.oeis.a071.A071830;

/**
 * A087789 Smallest number greater than n having the same greatest prime factor as n; a(1)=1.
 * @author Sean A. Irvine
 */
public class A087789 extends PrependSequence {

  /** Construct the sequence. */
  public A087789() {
    super(1, new A071830(), 1);
  }
}
