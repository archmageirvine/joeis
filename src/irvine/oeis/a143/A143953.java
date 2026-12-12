package irvine.oeis.a143;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A143953 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k peaks in their peak plateaux (0&lt;=k&lt;=n-1). A peak plateau is a run of consecutive peaks that is preceded by an upstep and followed by a down step; a peak consists of an upstep followed by a downstep.
 * @author Gregory Morse
 */
public class A143953 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A143953() {
    super(Mode.DYCK, Statistic.PLATEAU_PEAKS, n -> n - 1);
  }
}
