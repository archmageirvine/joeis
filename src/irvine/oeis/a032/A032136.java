package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032136 "CFJ" (necklace, size, labeled) transform of 1,2,3,4...
 * @author Sean A. Irvine
 */
public class A032136 extends A032134 {

  /** Construct the sequence. */
  public A032136() {
    super(Z::valueOf);
  }
}
