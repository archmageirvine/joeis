package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.a004.A004111;
import irvine.oeis.transform.CycleTransformSequence;

/**
 * A052817 Cycles of rooted trees t where for each t all subtrees at root are distinct. n is total number of nodes.
 * @author Sean A. Irvine
 */
public class A052817 extends CycleTransformSequence {

  /** Construct the sequence. */
  public A052817() {
    super(0, new A004111(), 1, Z.ZERO);
  }
}
