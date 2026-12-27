package irvine.oeis.a029;

import irvine.math.z.Z;
import irvine.oeis.a002.A002890;
import irvine.oeis.gf.LogarithmicDerivative;

/**
 * A029872 Low temperature series for spin-1/2 Ising specific heat on 2D square lattice.
 * @author Gregory Morse
 */
public class A029872 extends LogarithmicDerivative {

  private long mN = 1;

  private A029872(final A002890 f) {
    super(1, (n, sum) -> f.next());
    setOffset(0);
    f.next(); // Constant term of the partition function.
    super.next(); // The logarithmic derivative starts with a zero coefficient.
  }

  /** Construct the sequence. */
  public A029872() {
    this(new A002890());
  }

  @Override
  public Z next() {
    // 4 (x d/dx)^2 log F(x) / x^2.
    return super.next().multiply(4 * ++mN);
  }
}
