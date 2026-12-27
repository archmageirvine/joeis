package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.a335.A335615;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A338498 a(n) is the square root of n AND A335615(n) (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A338498 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A338498() {
    super(0, new A335615(), (n, k) -> Z.valueOf(n).and(k).sqrt());
  }
}
