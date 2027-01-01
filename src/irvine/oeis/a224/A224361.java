package irvine.oeis.a224;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A224361 The length of the Collatz (3k+1) sequence for all odd negative fractions and integers.
 * @author Gregory Morse
 */
public class A224361 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A224361() {
    super(1, new A224360(), k -> k.add(1));
  }
}
