package irvine.oeis.a099;

import irvine.oeis.CachedSequence;

/**
 * A099896 A permutation of the natural numbers where a(n) = n XOR [n/2] XOR [n/4].
 * @author Gregory Morse
 */
public class A099896 extends CachedSequence {

  /** Construct the sequence. */
  public A099896() {
    super(1, k -> k.xor(k.shiftRight(1)).xor(k.shiftRight(2)));
  }
}
