package irvine.oeis.a117;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.triangle.RestrictedPartTriangle;

/**
 * A117278 Triangle read by rows: T(n,k) is the number of partitions of n into k prime parts (n&gt;=2, 1&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A117278 extends RestrictedPartTriangle {

  /** Construct the sequence. */
  public A117278() {
    super(Predicates.PRIME::is, false, false);
    setOffset(2);
    super.next(); // Row 0
    super.next(); // Row 1
  }

  private int mN = 1;
  private int mLeft = 0;

  @Override
  public Z next() {
    if (mLeft == 0) {
      super.next(); // Omit column 0.
      mLeft = ++mN / 2;
    }
    --mLeft;
    return super.next();
  }
}
