package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000161;

/**
 * A118882 Numbers which are the sum of two squares in two or more different ways.
 * @author Gregory Morse
 */
public class A118882 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A118882() {
    super(0, new A000161(), k -> k.compareTo(Z.ONE) > 0);
  }
}
