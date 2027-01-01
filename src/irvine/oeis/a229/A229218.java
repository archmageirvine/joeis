package irvine.oeis.a229;

import irvine.oeis.InverseSequence;
import irvine.oeis.a228.A228407;

/**
 * A229218 Position of n in A228407.
 * @author Gregory Morse
 */
public class A229218 extends InverseSequence {

  /** Construct the sequence. */
  public A229218() {
    super(0, 0, new A228407());
  }
}
