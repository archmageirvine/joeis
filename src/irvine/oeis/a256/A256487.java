package irvine.oeis.a256;

import irvine.oeis.a219.A219178;
import irvine.oeis.a254.A254100;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A256487 a(n) = A254100(n) - A219178(n).
 * @author Gregory Morse
 */
public class A256487 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A256487() {
    super(1, SUB, "", new A254100(), new A219178());
  }
}
