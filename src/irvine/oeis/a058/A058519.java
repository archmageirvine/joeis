package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.a014.A014535;
import irvine.oeis.transform.CycleTransformSequence;

/**
 * A058519 Number of directed cycles of B-trees of order 3 with n labeled leaves.
 * @author Sean A. Irvine
 */
public class A058519 extends CycleTransformSequence {

  /** Construct the sequence. */
  public A058519() {
    super(0, new A014535(), 1, Z.ZERO);
  }
}
