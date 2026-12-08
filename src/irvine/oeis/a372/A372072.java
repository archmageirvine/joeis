package irvine.oeis.a372;

import irvine.oeis.InverseSequence;
import irvine.oeis.a373.A373390;

/**
 * A372072 Where n appears in A373390, or -1 if n never appears there.
 * @author Gregory Morse
 */
public class A372072 extends InverseSequence {

  /** Construct the sequence. */
  public A372072() {
    super(1, new A373390());
  }
}
