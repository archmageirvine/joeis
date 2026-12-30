package irvine.oeis.a072;

import irvine.math.z.Z;

/**
 * A072621 Permutation of natural numbers obtained from the permutation A072088 (one-based).
 * @author Gregory Morse
 */
public class A072621 extends A072619 {

  /** Construct the sequence. */
  public A072621() {
    setOffset(1);
  }

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
