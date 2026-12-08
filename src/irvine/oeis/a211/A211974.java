package irvine.oeis.a211;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a161.A161336;

/**
 * A211974 Number of E-toothpicks added at n-th stage in the structure of A161336.
 * @author Gregory Morse
 */
public class A211974 extends DifferenceSequence {

  /** Construct the sequence. */
  public A211974() {
    super(0, new PrependSequence(new A161336(), 0));
  }
}
