package irvine.oeis.a402;

import irvine.oeis.a122.A122242;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402822 allocated for Antti Karttunen.
 * @author Gregory Morse
 */
public class A402822 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A402822() {
    super(1, new A122242(), A402820::excess);
  }
}
