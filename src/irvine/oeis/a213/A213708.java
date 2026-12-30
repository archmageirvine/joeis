package irvine.oeis.a213;

import irvine.oeis.PrependSequence;
import irvine.oeis.a173.A173601;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A213708 a(n) is the least inverse of A071542, i.e., minimal i such that A071542(i) = n.
 * @author Gregory Morse
 */
public class A213708 extends PrependSequence {

  /** Construct the sequence. */
  public A213708() {
    super(0, new SimpleTransformSequence(0, new A173601(), k -> k.add(1)), 0);
  }
}
