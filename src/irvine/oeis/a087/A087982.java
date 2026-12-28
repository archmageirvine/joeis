package irvine.oeis.a087;

import irvine.oeis.PrependSequence;

/**
 * A087982 Maximal permanent of a nonsingular n X n (+1,-1)-matrix.
 * @author Sean A. Irvine
 */
public class A087982 extends PrependSequence {

  /** Construct the sequence. */
  public A087982() {
    super(1, new A087981().skip(4), 1, 0, 2, 8);
  }
}

