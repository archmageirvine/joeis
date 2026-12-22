package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a305.A305236;

/**
 * A307527 Odd terms in A305236.
 * @author Gregory Morse
 */
public class A307527 extends FilterSequence {

  /** Construct the sequence. */
  public A307527() {
    super(1, new A305236(), Z::isOdd);
  }
}
