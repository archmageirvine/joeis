package irvine.oeis.a402;

import irvine.oeis.a072.A072867;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402927 allocated for Karan Sharma.
 * @author Gregory Morse
 */
public class A402927 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A402927() {
    super(0, new A072867(), u -> u.multiply(121));
  }
}
