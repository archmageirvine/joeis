package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a252.A252753;

/**
 * A253789 Fixed points of f(n) = A252753(n-1).
 * @author Gregory Morse
 */
public class A253789 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A253789() {
    super(1, 1, new A252753(), (n, v) -> v.equals(Z.valueOf(n)));
  }
}
