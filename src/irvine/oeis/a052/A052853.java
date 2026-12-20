package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.a050.A050383;
import irvine.oeis.transform.CycleTransformSequence;

/**
 * A052853 A simple grammar.
 * @author Sean A. Irvine
 */
public class A052853 extends CycleTransformSequence {

  /** Construct the sequence. */
  public A052853() {
    super(0, new A050383(), 0, Z.ZERO);
  }
}
