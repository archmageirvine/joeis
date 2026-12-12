package irvine.oeis.a342;

import irvine.oeis.a161.A161645;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342271 A161645(n)/3.
 * @author Gregory Morse
 */
public class A342271 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342271() {
    super(2, new A161645().skip(2), k -> k.divide(3));
  }
}
