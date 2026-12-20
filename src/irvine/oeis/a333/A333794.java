package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A333794 a(1) = 1, for n &gt; 1, a(n) = n + a(n-A052126(n)).
 * @author Gregory Morse
 */
public class A333794 extends CachedSequence {

  /** Construct the sequence. */
  public A333794() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    return n == 1 ? Z.ONE : a(n - n / Functions.GPF.i(n)).add(n);
  }
}
