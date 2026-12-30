package irvine.oeis.a072;

import irvine.math.z.Z;

/**
 * A072622 Permutation of natural numbers obtained from the permutation A072089 (one-based).
 * @author Gregory Morse
 */
public class A072622 extends A072620 {

  /** Construct the sequence. */
  public A072622() {
    setOffset(1);
  }

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
