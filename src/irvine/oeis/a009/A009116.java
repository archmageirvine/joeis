package irvine.oeis.a009;

import irvine.oeis.recur.LinearRecurrence;

/**
 * A009116 Expansion of e.g.f. cos(x) / exp(x).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A009116 extends LinearRecurrence {

  /** Construct the sequence. */
  public A009116() {
    // The coefficients are the real parts of (-1+i)^n.
    super(0, new long[] {-2, -2}, new long[] {1, -1});
  }
}
