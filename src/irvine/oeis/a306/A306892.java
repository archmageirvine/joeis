package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.a006.A006372;
import irvine.oeis.transform.InverseEulerTransform;

/**
 * A306892 Isomorphism classes of connected 2-regular digraphs on n nodes, allowing multiarcs and loops.
 * @author Gregory Morse
 */
public class A306892 extends InverseEulerTransform {

  /** Construct the sequence. */
  public A306892() {
    super(0, new A006372().skip(), 0, Z.ONE);
  }
}
