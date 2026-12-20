package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a007.A007122;
import irvine.oeis.transform.WeighTransformSequence;

/**
 * A005219 Number of unlabeled identity unit interval graphs.
 * @author Sean A. Irvine
 */
public class A005219 extends WeighTransformSequence {

  /** Construct the sequence. */
  public A005219() {
    super(1, new PrependSequence(new A007122(), Z.ZERO));
    super.next(); // Omit the empty graph.
  }
}
