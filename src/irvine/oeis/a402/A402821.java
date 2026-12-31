package irvine.oeis.a402;

import irvine.oeis.a110.A110240;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402821 allocated for Antti Karttunen.
 * @author Gregory Morse
 */
public class A402821 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A402821() {
    super(0, new A110240(), A402820::excess);
  }
}
