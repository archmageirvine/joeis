package irvine.oeis.a238;

import irvine.oeis.InverseSequence;
import irvine.oeis.PrependSequence;

/**
 * A238621 Position of first occurrence of n in A238525.
 * @author Gregory Morse
 */
public class A238621 extends PrependSequence {

  /** Construct the sequence. */
  public A238621() {
    super(0, new InverseSequence(1, new A238525()), 1);
  }
}
