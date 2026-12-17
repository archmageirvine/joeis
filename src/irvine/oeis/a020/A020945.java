package irvine.oeis.a020;

import irvine.math.z.Z;

/**
 * A020945 a(2n+1) = |a(2n) - a(2n-1)|, a(2n) = a(n) + a(n-1).
 * @author Sean A. Irvine
 */
public class A020945 extends A020943 {

  /** Construct the sequence. */
  public A020945() {
    super(Z.ONE);
  }
}
