package irvine.oeis.a191;

import irvine.oeis.a094.A094449;

/**
 * A191395 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths of length n (i.e., of Motzkin paths of length n with no (1,0)-steps at positive heights) for which the sum of the heights of its base pyramid is k. A base pyramid is a factor of the form U^j D^j (j&gt;0), starting at the horizontal axis. Here U=(1,1) and D=(1,-1).
 * @author Gregory Morse
 */
public class A191395 extends A094449 {

  /** Construct the sequence. */
  public A191395() {
    super(true);
  }
}
