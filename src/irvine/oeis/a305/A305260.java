package irvine.oeis.a305;

import irvine.math.z.Z;

/**
 * A305260 A linear mapping a(n) = x + y*n of pairs of nonnegative integers (x,y), where the pairs are enumerated first by radial coordinate r and in case of ties, by polar angle 0 &lt;= phi &lt;= Pi/2 in a polar coordinate system.
 * @author Gregory Morse
 */
public class A305260 extends A305575 {

  private long mN = -1;

  /** Construct the sequence. */
  public A305260() {
    super(true);
  }

  @Override
  protected Z value(final long x, final long y) {
    return Z.valueOf(y).multiply(++mN).add(x);
  }
}
