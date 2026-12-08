package irvine.oeis.a253;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A253558 a(n) = A253556(n) + 1.
 * @author Gregory Morse
 */
public class A253558 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A253558() {
    super(1, new A253556(), n -> n.add(1));
  }
}
