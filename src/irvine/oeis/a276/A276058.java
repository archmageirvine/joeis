package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.a275.A275438;

/**
 * A276058 Triangle read by rows: T(n,k) is the number of compositions of n with parts in {3,4,5,6,...} and having asymmetry degree equal to k (n&gt;=0; 0&lt;=k&lt;=floor(n/7)).
 * @author Gregory Morse
 */
public class A276058 extends A275438 {

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A276058() {
    super(k -> k >= 3, 7);
  }

  @Override
  public Z next() {
    final Z t = super.next();
    if (mFirst) {
      mFirst = false;
      // The published triangle omits the empty rows for n = 1 and n = 2.
      super.next();
      super.next();
    }
    return t;
  }
}
