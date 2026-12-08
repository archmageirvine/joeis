package irvine.oeis.a252;

import irvine.oeis.a019.A019565;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A252868 Squarefree version of A252867.
 * @author Gregory Morse
 */
public class A252868 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A252868() {
    super(1, new A252867(), new A019565()::a);
  }
}
