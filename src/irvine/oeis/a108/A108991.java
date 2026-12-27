package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A108991 Main diagonal of triangle A108990, in which the g.f. of row n, R_n(x), satisfies: [x^k] R_{n+1}(x) = [x^k] (1 + x*R_n(x))^(n+1) for k=0..n+1.
 * @author Gregory Morse
 */
public class A108991 extends Sequence0 {

  private final A108990 mTriangle = new A108990();
  private int mN;

  protected A108991(final int diagonal) {
    mN = diagonal;
    mTriangle.skip(diagonal * (diagonal + 1) / 2);
  }

  /** Construct the sequence. */
  public A108991() {
    this(0);
  }

  @Override
  public Z next() {
    final Z t = mTriangle.next();
    mTriangle.skip(++mN);
    return t;
  }
}
