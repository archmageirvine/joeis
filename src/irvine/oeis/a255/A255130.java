package irvine.oeis.a255;

import irvine.oeis.InverseSequence;
import irvine.oeis.PrependSequence;

/**
 * A255130 Inverse permutation to A255129.
 * @author Gregory Morse
 */
public class A255130 extends InverseSequence {

  /** Construct the sequence. */
  public A255130() {
    // The OEIS cross-reference specifies the missing fixed point of A255129.
    super(new PrependSequence(1, new A255129(), 1), 1);
  }
}
