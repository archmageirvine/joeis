package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A292377 a(1) = 0, and for n &gt; 1, a(n) = a(A252463(n)) + [n == 3 (mod 4)].
 * @author Gregory Morse
 */
public class A292377 extends CachedSequence {

  /** Construct the sequence. */
  public A292377() {
    this(new A292383());
  }

  private A292377(final A292383 mask) {
    super(1, n -> Z.valueOf(mask.a(n).bitCount()));
  }
}
