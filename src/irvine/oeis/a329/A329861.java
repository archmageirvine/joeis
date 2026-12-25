package irvine.oeis.a329;

import irvine.oeis.base.CompositionResistanceCounts;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A329861 Triangle read by rows where T(n,k) is the number of compositions of n with cuts-resistance k.
 * @author Gregory Morse
 */
public class A329861 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A329861() {
    super(0, 0, 0, new CompositionResistanceCounts(false, true)::cuts);
  }
}
