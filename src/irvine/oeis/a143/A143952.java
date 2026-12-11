package irvine.oeis.a143;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A143952 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k peak plateaux (0&lt;=k&lt;=floor(n/2)). A peak plateau is a run of consecutive peaks that is preceded by an upstep and followed by a down step; a peak consists of an upstep followed by a downstep.
 * @author Gregory Morse
 */
public class A143952 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A143952() {
    super(Mode.DYCK, Statistic.PLATEAUX, n -> n / 2);
  }
}
