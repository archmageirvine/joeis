package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a228.A228085;

/**
 * A230058 Numbers of the form k + wt(k) for at least two distinct k, where wt(k) = A000120(k) is the binary weight of k.
 * @author Gregory Morse
 */
public class A230058 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A230058() {
    super(1, 0, new A228085(), k -> k.compareTo(Z.ONE) > 0);
  }
}
