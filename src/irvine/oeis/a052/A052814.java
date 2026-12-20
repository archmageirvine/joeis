package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.transform.WeighTransformSequence;

/**
 * A052814 A simple grammar.
 * @author Sean A. Irvine
 */
public class A052814 extends PrependSequence {

  /** Construct the sequence. */
  public A052814() {
    super(0, new WeighTransformSequence(1, new A052831()), Z.ZERO);
  }
}
