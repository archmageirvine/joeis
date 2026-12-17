package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032135 "CFJ" (necklace, size, labeled) transform of 2,1,1,1...
 * @author Sean A. Irvine
 */
public class A032135 extends A032134 {

  /** Construct the sequence. */
  public A032135() {
    super(k -> k == 1 ? Z.TWO : Z.ONE);
  }
}
