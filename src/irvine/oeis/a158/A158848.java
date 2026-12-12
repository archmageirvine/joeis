package irvine.oeis.a158;

import irvine.oeis.a086.A086081;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A158848 Prime numbers p where 2^k-p is prime, with k&gt;6 and minimal.
 * @author Gregory Morse
 */
public class A158848 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A158848() {
    super(1, new A086081().skip(11), k -> k);
  }
}
