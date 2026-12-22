package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A292684 a(n) is the number of positive integers k not divisible by 10 such that f(kN) = f(N) for N = A292683(n) and f(x) = x / (x without its first digit: A217657(x)).
 * @author Gregory Morse
 */
public class A292684 extends Sequence1 {

  private final A292683 mSource = new A292683();

  @Override
  public Z next() {
    return Z.valueOf(A292683.multipliers(mSource.next()).size());
  }

  /** Construct the sequence. */
  public A292684() {
    super();
  }
}
